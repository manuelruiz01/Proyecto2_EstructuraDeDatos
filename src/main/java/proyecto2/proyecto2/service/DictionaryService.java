package proyecto2.proyecto2.service;

import org.springframework.stereotype.Service;
import proyecto2.proyecto2.dataStructures.ColaDePrioridad;
import proyecto2.proyecto2.dataStructures.TablaHash;
import proyecto2.proyecto2.dataStructures.Trie;
import proyecto2.proyecto2.entity.Palabra;
import proyecto2.proyecto2.model.CreatePalabraRequest;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class DictionaryService {

    //Comparador para elaborar un maxheap de frecuencias (top k palabras mas frecuentes), las de mayor frecuencia primero
    private Comparator<Palabra> comparadorPorFrecuencia = (a,b)-> Integer.compare(b.getFrecuencia(), a.getFrecuencia());

    //Comparador para elaborar minheap por valor alfabetico (top k de palabras con menor valor alfabeticamente)
    private Comparator<Palabra> comparadorPorLetras = ( a,b)-> a.getPalabra().compareTo(b.getPalabra());

    //Estructuras de datos
    private Trie<Palabra> trie;
    private TablaHash<Integer, Palabra> hashMapPorId;
    private TablaHash<String, Palabra> hashMapPorPalabra;



    //Auxiliares
    private List<Palabra> palabrasCsv;
    private int idInicial;


    public DictionaryService(){
        trie = new Trie<>();
        hashMapPorId = new TablaHash<>();
        hashMapPorPalabra = new TablaHash<>();
        idInicial = 0;
        palabrasCsv = new ArrayList<>();

    }

    //importacion
    public void importar (String ruta){
        try{
            String linea;
            try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
                while((linea = br.readLine()) != null){
                    String[] datos  = linea.split(",");
                    int id = Integer.parseInt(datos[0]);
                    String nombre = datos[1];
                    String significado = datos[2];
                    int frecuencia = Integer.parseInt(datos[3]);
                    Palabra palabra = new Palabra(id,nombre,significado,frecuencia);

                    palabrasCsv.add(palabra);

                }
                idInicial = palabrasCsv.getLast().getId();

                for(Palabra palabra: palabrasCsv){
                    trie.insert(palabra.getPalabra(), palabra);
                    hashMapPorPalabra.put(palabra.getPalabra(), palabra);
                    hashMapPorId.put(palabra.getId(), palabra);
                }

            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }


    }

    //exportacion automatica


    public void guardar (String ruta){
        List<Palabra> palabrasExportar = hashMapPorId.traverse();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            for(Palabra palabra: palabrasExportar) {
                bw.write(palabra.toString());
                bw.newLine();
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }


    }



    //Creacion
    public Palabra crear (CreatePalabraRequest palabraIngresada){
        idInicial++;
        Palabra palabra = new Palabra(idInicial, palabraIngresada.getPalabra(), palabraIngresada.getSignificado(), 1);

        trie.insert(palabra.getPalabra(), palabra);
        hashMapPorId.put(palabra.getId(), palabra);
        hashMapPorPalabra.put(palabra.getPalabra(), palabra);

        guardar("diccionario.csv");

        return palabra;
    }

    //Actualizacion
    public void actualizar (Palabra palabraActualizada){
        Palabra palabraExistente = hashMapPorId.get(palabraActualizada.getId());

        if(palabraExistente == null){
            return;
        }

        trie.remove(palabraExistente.getPalabra());
        hashMapPorPalabra.remove(palabraExistente.getPalabra());
        hashMapPorId.remove(palabraExistente.getId());


        hashMapPorId.put(palabraActualizada.getId(), palabraActualizada);
        hashMapPorPalabra.put(palabraActualizada.getPalabra(), palabraActualizada);
        trie.insert(palabraActualizada.getPalabra(), palabraActualizada);
        guardar("diccionario.csv");

    }



    //Busquedas
    public Palabra buscarPorid(int id){
        return hashMapPorId.get(id);
    }

    public List<Palabra> buscarPorPrefijo(String prefijo, int limite, String criterio, String orden){
        List<Palabra> resultado = new ArrayList<>();
        resultado = trie.prefixSearch(prefijo,limite);
        ordenarPorCriterio(resultado,limite,criterio,orden);
        return resultado;

    }

    public List<Palabra> buscarPorComodin(String palabra, int limite, String criterio, String orden){
        List<Palabra> resultado = new ArrayList<>();
        resultado = trie.wildcardSearch(palabra,limite);
        ordenarPorCriterio(resultado,limite,criterio,orden);
        return resultado;

    }

    public Palabra buscarPorPalabra(String palabra){
        return hashMapPorPalabra.get(palabra);
    }

    //Eliminacion

    public String eliminarPalabra (String palabraAEliminar){
        Palabra palabra = hashMapPorPalabra.get(palabraAEliminar);
        if(palabra == null){
            return "Palabra no encontrada";
        }

        hashMapPorPalabra.remove(palabra.getPalabra());
        trie.remove(palabra.getPalabra());
        hashMapPorId.remove(palabra.getId());


        guardar("diccionario.csv");
        return "Palabra eliminada con exito";

    }

    //Ordenamiento segun criterios

    public void ordenarPorCriterio(List<Palabra> palabras, int limite, String criterio, String orden){
        Comparator<Palabra> comparador;

        if(criterio.equalsIgnoreCase("frecuencia")){
            if(orden.equalsIgnoreCase("desc")){
                comparador = (a,b)->Integer.compare(b.getFrecuencia(), a.getFrecuencia());

            }else{
                comparador = (a,b)->Integer.compare(a.getFrecuencia(), b.getFrecuencia());
            }

        } else{
            if(orden.equalsIgnoreCase("desc")){
                comparador = (a,b)->b.getPalabra().compareTo(a.getPalabra());

            }else{
                comparador = (a,b)->a.getPalabra().compareTo(b.getPalabra());

            }
        }
        palabras.sort(comparador);
    }


    //Top K
    public Palabra[] topKMasFrecuentes(int k){
        ColaDePrioridad<Palabra> colaDePrioridadPorFrecuencia = new ColaDePrioridad<>(comparadorPorFrecuencia);
        List<Palabra> palabras = hashMapPorId.traverse();
        for(Palabra palabra : palabras){
            colaDePrioridadPorFrecuencia.insertar(palabra);
        }

        Palabra[] topk = new Palabra[k];
        for(int i = 0; i < k; i++){
            topk[i] = colaDePrioridadPorFrecuencia.extraer();
        }
        return topk;
    }

    public Palabra[] topKAlfabeticamente(int k){
        ColaDePrioridad<Palabra> colaDePrioridadAlfabetica = new ColaDePrioridad<>(comparadorPorLetras);
        List<Palabra> palabras = hashMapPorId.traverse();
        for(Palabra palabra : palabras){
            colaDePrioridadAlfabetica.insertar(palabra);
        }

        Palabra[] topk = new Palabra[k];
        for(int i = 0; i < k; i++){
            topk[i] = colaDePrioridadAlfabetica.extraer();
        }
        return topk;

    }









}
