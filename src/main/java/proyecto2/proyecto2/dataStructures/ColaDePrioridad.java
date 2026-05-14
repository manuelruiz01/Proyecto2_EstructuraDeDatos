package proyecto2.proyecto2.dataStructures;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ColaDePrioridad<T> {
    private List<T> heap;
    private Comparator<T> comparador;
    public long tiempoInsercion;
    public long tiempoEliminacion;



    public ColaDePrioridad(Comparator<T> comparador){
        this.heap = new ArrayList<>();
        this.comparador = comparador ;
    }

    //Insercion
    public void insertar(T elemento){ //Inserta al final, como si fuera una hoja simulando un arbol binario en la lista. Luego lo sube en el arbol binario hasta la posicion que le corresponde, que en el caso de eventos es segun prioridad
        long inicio = System.nanoTime();
        heap.add(elemento);
        reordenarArriba(heap.size()-1);
        tiempoInsercion += System.nanoTime() - inicio;

    }

    //Extraccion
    //Siempre se extrae el elemento con mayor o menor prioridad, dependiendo si se esta manejando un min o max heap. Este valor se devuelve y se elimina del heap
    public T extraer(){
        long inicio = System.nanoTime();
        if(heap.isEmpty()) return null;
        T raiz = heap.getFirst();
        T ultimo = heap.removeLast();

        if(!heap.isEmpty()){
            heap.set(0, ultimo);
            reordenarAbajo(0);
        }
        tiempoEliminacion+= System.nanoTime() - inicio;
        return raiz;
    }



    //Ver elemento con mayor prioridad
    public T peek(){
        if(heap.isEmpty()) return null;
        return heap.get(0);
    }


    //Reordenamiento hacia arriba
    private void reordenarArriba(int indice){ //Compara el valor a insertado con el padre y mientras tenga mayor prioridad lo sube, de manera que el valor insertado pasa a ser el padre del valor que era el padre
        while(indice > 0){
            int padre = (indice - 1)/2;
            if(comparador.compare(heap.get(indice), heap.get(padre)) < 0){
                T temp = heap.get(indice);
                heap.set(indice, heap.get(padre));
                heap.set(padre, temp);
                indice = padre;

            }else{
                break;
            }
        }
    }

    //Reordenamiento hacia abajo
    private void reordenarAbajo(int indice){
        int size  = heap.size();
        while(true){
            int izquierdo = 2*indice + 1; //valor dentro de la lista que representa el hijo izquierdo del valor actual dentro de la lista
            int derecho = 2*indice + 2; //valor dentro de la lista que representa el hijo derecho del valor actual dentro de la lista
            int prioridadMayor = indice;

            //Busca el hijo con mayor prioridad e intercambia de posicion con el hijo con mas prioridad
            if(izquierdo < size && comparador.compare(heap.get(izquierdo), heap.get(prioridadMayor)) < 0){
                prioridadMayor = izquierdo;
            }
            if(derecho<size && comparador.compare(heap.get(derecho), heap.get(prioridadMayor)) < 0){
                prioridadMayor = derecho;
            }
            if(prioridadMayor != indice){
                T temp = heap.get(indice);
                heap.set(indice, heap.get(prioridadMayor));
                heap.set(prioridadMayor, temp);
                indice = prioridadMayor;

            }else {
                break;
            }
        }

    }



    //Esta vacio
    public boolean isEmpty(){ return heap.isEmpty();}


}
