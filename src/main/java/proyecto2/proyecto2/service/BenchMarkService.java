package proyecto2.proyecto2.service;

import org.springframework.stereotype.Service;
import proyecto2.proyecto2.dataStructures.ColaDePrioridad;
import proyecto2.proyecto2.dataStructures.TablaHash;
import proyecto2.proyecto2.dataStructures.Trie;
import proyecto2.proyecto2.entity.Palabra;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

@Service
public class BenchMarkService {
    //Comparador para elaborar un maxheap de frecuencias (top k palabras mas frecuentes), las de mayor frecuencia primero
    private Comparator<Palabra> comparadorPorFrecuencia = (a, b)-> Integer.compare(b.getFrecuencia(), a.getFrecuencia());

    //Comparador para elaborar minheap por valor alfabetico (top k de palabras con menor valor alfabeticamente)
    private Comparator<Palabra> comparadorPorLetras = ( a,b)-> a.getPalabra().compareTo(b.getPalabra());

    //Estructuras de datos
    private Trie<Palabra> trie;
    private TablaHash<Integer, Palabra> hashMapPorId;
    private TablaHash<String, Palabra> hashMapPorPalabra;
    ColaDePrioridad<Palabra> colaDePrioridadPorFrecuencia = new ColaDePrioridad<>(comparadorPorFrecuencia);
    ColaDePrioridad<Palabra> colaDePrioridadAlfabetica = new ColaDePrioridad<>(comparadorPorLetras);

    public String Simulacion(){
        String abecedario = "abcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        int cantPalabras = 10;
        List<String> palabrasCreadas = new ArrayList<>();

        trie = new Trie<Palabra>();
        hashMapPorPalabra = new TablaHash<>();
        hashMapPorId = new TablaHash<>();
        colaDePrioridadPorFrecuencia = new ColaDePrioridad<>(comparadorPorFrecuencia);
        colaDePrioridadAlfabetica = new ColaDePrioridad<>(comparadorPorLetras);


        //insercion de palabras aleatorias con frecuencias aleatorias
        for(int i = 1; i <= cantPalabras; i++){
            int longitud = random.nextInt(5,10);
            StringBuilder palabra = new StringBuilder();
            int frecuencia = random.nextInt(1,10);
            for( int j = 0; j < longitud; j++){
                int indice = random.nextInt(abecedario.length());
                palabra.append(abecedario.charAt(indice));
            }
            Palabra word = new Palabra(i,palabra.toString(),"significado",frecuencia);
            trie.insert(word.getPalabra(),word);
            hashMapPorId.put(i,word);
            hashMapPorPalabra.put(word.getPalabra(),word);
            colaDePrioridadPorFrecuencia.insertar(word);
            colaDePrioridadAlfabetica.insertar(word);
            palabrasCreadas.add(palabra.toString());

        }

        //extraccion de colas de prioridades
        for(int i = 1; i <= 5; i++){
            colaDePrioridadPorFrecuencia.extraer();
            colaDePrioridadAlfabetica.extraer();
        }

        //busquedas  y eliminaciones
        for(int i = 1; i <= cantPalabras; i++){
            hashMapPorPalabra.get(palabrasCreadas.get(i-1));
            trie.prefixSearch(palabrasCreadas.get(i-1),1);

            hashMapPorPalabra.remove(palabrasCreadas.get(i-1));
            trie.remove(palabrasCreadas.get(i-1));

        }

        StringBuilder resultados = new StringBuilder();
        resultados.append("Trie:\n");
        resultados.append("Tiempo de insercion: " + trie.tiempoInsercion + "\n");
        resultados.append("Tiempo de eliminacion: " + trie.tiempoEliminacion + "\n");
        resultados.append("Tiempo de busqueda: " + trie.tiempoBusqueda + "\n");
        resultados.append("\nHashMap por palabras:\n");
        resultados.append("Tiempo de insercion: " + hashMapPorPalabra.tiempoInsercion + "\n");
        resultados.append("Tiempo de eliminacion: " + hashMapPorPalabra.tiempoEliminacion + "\n");
        resultados.append("Tiempo de busqueda: " + hashMapPorPalabra.tiempoBusqueda + "\n");
        resultados.append("\nCola de prioridades de frecuencias:\n");
        resultados.append("Tiempo de insercion: " + colaDePrioridadPorFrecuencia.tiempoInsercion + "\n");
        resultados.append("Tiempo de eliminacion: " + colaDePrioridadPorFrecuencia.tiempoEliminacion + "\n");
        resultados.append("\nCola de prioridades de valor alfabetico:\n");
        resultados.append("Tiempo de insercion: " + colaDePrioridadAlfabetica.tiempoInsercion + "\n");
        resultados.append("Tiempo de eliminacion: " + colaDePrioridadAlfabetica.tiempoEliminacion + "\n");

        return resultados.toString();


    }


}
