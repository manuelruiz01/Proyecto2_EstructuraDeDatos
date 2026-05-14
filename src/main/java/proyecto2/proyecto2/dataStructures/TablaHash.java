package proyecto2.proyecto2.dataStructures;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TablaHash<K,V> {
    private List<Element<K,V>>[] hashTable;
    private final int MAX_SIZE = 101;
    public long tiempoInsercion;
    public long tiempoEliminacion;
    public long tiempoBusqueda;


    public TablaHash(){
        hashTable = new List[MAX_SIZE];

    }

    private int hash(K key){
        return Math.abs(key.hashCode()% MAX_SIZE);
    }

    public void put(K key, V value){
        long inicio = System.nanoTime();
        Element <K,V> element = new Element<>(key, value);
        int hashedKey = hash(key);

        if(hashTable[hashedKey] == null){
            hashTable[hashedKey] = new LinkedList<>();
        }

        for(Element<K,V> e: hashTable[hashedKey]){
            if(e.key.equals(key)){
                e.value = value;
                return;
            }
        }
        hashTable[hashedKey].add(element);
        tiempoInsercion += System.nanoTime() - inicio;

    }

    public V get(K key){
        long inicio = System.nanoTime();
        int hashedKey = hash(key);

        if(hashTable[hashedKey] == null){
            tiempoBusqueda += System.nanoTime() - inicio;
            return null;
        }
        for(Element<K,V> e: hashTable[hashedKey]){
            if(e.key.equals(key)){
                tiempoBusqueda += System.nanoTime() - inicio;
                return e.value;
            }
        }
        tiempoBusqueda += System.nanoTime() - inicio;
        return null;
    }

    public void remove (K key){
        long inicio = System.nanoTime();
        int hashedKey = hash(key);

        if(hashTable[hashedKey] == null){
            return;
        }

        Iterator<Element<K,V>> node = hashTable[hashedKey].iterator();
        while(node.hasNext()){
            Element<K,V> current = node.next();
            if(current.key.equals(key)){
                node.remove();
                tiempoEliminacion += System.nanoTime() - inicio;
                return;
            }
        }

    }

    public List<V> traverse(){
        List<V> resultado = new LinkedList<>();
        for(int i = 0; i < hashTable.length; i++){
            if(hashTable[i] != null){
                for(Element<K,V> e: hashTable[i]){
                    resultado.add(e.value);
                }
            }
        }
        return resultado;
    }


    private static class Element<K,V>{
        public K key;
        public V value;
        public Element(K key, V value){
            this.key = key;
            this.value = value;
        }
    }
}
