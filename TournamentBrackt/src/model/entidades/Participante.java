package model.entidades;

public class Participante {
    private String nombre;
    private int seed;
    private boolean bye;

    public Participante(String nombre, int seed) {
        this(nombre, seed, false);
    }

    public Participante(String nombre, int seed, boolean bye) {
        this.nombre = nombre;
        this.seed = seed;
        this.bye = bye;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getSeed() {
        return seed;
    }

    public void setSeed(int seed) {
        this.seed = seed;
    }

    public boolean isBye() {
        return bye;
    }

    public void setBye(boolean bye) {
        this.bye = bye;
    }

    @Override
    public String toString() {
        return nombre + " (seed " + seed + (bye ? ", BYE" : "") + ")";
    }
}
