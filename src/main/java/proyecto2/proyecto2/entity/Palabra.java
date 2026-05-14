package proyecto2.proyecto2.entity;



public class Palabra {
    private int id;
    private String palabra;
    private String significado;
    private int frecuencia;

    public Palabra(int id, String palabra, String significado, int frecuencia) {
        this.palabra = palabra;
        this.significado = significado;
        this.frecuencia = frecuencia;
        this.id = id;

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


    public void setId(int id) {
        this.id = id;
    }

    public void setPalabra(String palabra) {
        this.palabra = palabra;
    }

    public void setSignificado(String significado) {
        this.significado = significado;
    }

    @Override
    public String toString() {
        return id+","+palabra+","+significado+","+frecuencia;
    }
}
