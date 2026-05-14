package proyecto2.proyecto2.model;

public class Palabra {
    private int id;
    private String palabra;
    private String significado;
    private int frecuencia;

    public Palabra(int id, String palabra, String significado) {
        this.id = id;
        this.palabra = palabra;
        this.significado = significado;
        this.frecuencia = 1;
    }

    public int getId() {
        return id;
    }

    public String getPalabra() {
        return palabra;
    }

    public String getSignificado() {
        return significado;
    }

    public int getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(int frecuencia) {
        this.frecuencia = frecuencia;
    }


}
