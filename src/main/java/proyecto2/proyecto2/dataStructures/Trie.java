package proyecto2.proyecto2.dataStructures;

import java.util.ArrayList;
import java.util.List;

public class Trie<T> {
    private Node<T> root;
    public long tiempoInsercion;
    public long tiempoEliminacion;
    public long tiempoBusqueda;

    public Trie() {

        root = new Node<>();
    }

    //Insercion
    public void insert(String word, T value) {
        long inicio = System.nanoTime();
        Node<T> current = root;

        for(char c: word.toCharArray()) {
            if(current.children[c-'a'] == null) {
                current.children[c-'a'] = new Node<>();
            }

            current = current.children[c-'a'];
        }
        current.isLast = true;
        current.value=value;
        current.frecuency++;
        tiempoInsercion += System.nanoTime() - inicio;
    }

    //Eliminar

    public boolean remove (String word) {
        long inicio = System.nanoTime();
        Node<T> deletedWord = wordRemove(root,word,0);
        if(deletedWord == null) {
            return false;
        }
        tiempoEliminacion += System.nanoTime() - inicio;

        return true;

    }


    private Node<T> wordRemove(Node<T> node, String word, int height) {
        if(node == null) {
            return null;
        }

        if(height == word.length()) {

            if(node.isLast) {
                node.isLast = false;
            }

            if(isEmpty(node)){
                node = null;
            }
            return node;
        }

        int index = word.charAt(height) - 'a';

        node.children[index] = wordRemove(node.children[index],word,height+1);

        if(node.children[index] != null && isEmpty(node.children[index]) && node.isLast ==  false) {
            node = null;
        }

        return node;

    }

    private boolean isEmpty(Node<T> node) {
        for(int i = 0; i < node.children.length; i++){
            if(node.children[i] != null){
                return false;
            }
        }
        return true;
    }


    //Recolector de palabras que empiezan con el prefijo dado
    public List<T> prefixSearch(String prefix, int limit) {
        long inicio = System.nanoTime();
        Node<T> current = root;
        List<T> result = new ArrayList<>();

        for(char c: prefix.toCharArray()) {
            if(current.children[c-'a'] == null) {
                return null;
            }
            current =  current.children[c-'a'];
        }

        dfsPrefixSearch(current,result,limit);
        tiempoBusqueda += System.nanoTime() - inicio;

        return result;
    }


    private void dfsPrefixSearch(Node<T> current, List<T> result, int limit) {
        if(current == null || result.size() == limit) {
            return;
        }
        if(current.isLast) {
            result.add(current.value);
        }
        for(int i = 0; i<current.children.length; i++) {
            if(current.children[i] != null) {
                dfsPrefixSearch(current.children[i],result,limit);
            }
        }
    }

    //Recolector de todas las palabras que tienen los mismo caracteres que la palabra con comodines * a buscar
    public List<T> wildcardSearch(String word, int limite) {
        List<T> result = new ArrayList<>();
        dfs(root,word,0,result,limite);
        return result;

    }
    private void dfs(Node<T> node, String word, int index, List<T> result, int limite) {
        if(node == null) return;

        if(result.size() >= limite) {
            return;
        }

        if(index == word.length()) {
            if(node.isLast) {
                result.add(node.value);
            }
            return;
        }
        char c = word.charAt(index);
        if(c != '*'){
            dfs(node.children[c-'a'], word, index+1, result,limite);
        }else{


            for(int i= 0; i<26; i++) {

                if(result.size() >= limite) {
                    return;
                }
                if (node.children[i] != null) {
                    dfs(node.children[i], word, index+1, result,limite);
                }

            }
        }

    }


    private static class Node<T>{
        public Node<T>[] children;
        public boolean isLast;
        public T value;
        public int frecuency;

        public Node() {
            children = new Node[26];
            isLast = false;
            frecuency = 1;


        }
    }
}
