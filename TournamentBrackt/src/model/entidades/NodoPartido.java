package model.entidades;

public class NodoPartido {
    private String id;
    private int ronda;
    private NodoPartido hijoIzquierdo;
    private NodoPartido hijoDerecho;
    private NodoPartido padre;
    private Participante participanteA;
    private Participante participanteB;
    private Participante ganador;
    private Participante perdedor;

    public NodoPartido(String id, int ronda) {
        this.id = id;
        this.ronda = ronda;
    }

    public String getId() {
        return id;
    }

    public int getRonda() {
        return ronda;
    }

    public NodoPartido getHijoIzquierdo() {
        return hijoIzquierdo;
    }

    public void setHijoIzquierdo(NodoPartido hijoIzquierdo) {
        this.hijoIzquierdo = hijoIzquierdo;
    }

    public NodoPartido getHijoDerecho() {
        return hijoDerecho;
    }

    public void setHijoDerecho(NodoPartido hijoDerecho) {
        this.hijoDerecho = hijoDerecho;
    }

    public NodoPartido getPadre() {
        return padre;
    }

    public void setPadre(NodoPartido padre) {
        this.padre = padre;
    }

    public Participante getParticipanteA() {
        return participanteA;
    }

    public void setParticipanteA(Participante participanteA) {
        this.participanteA = participanteA;
    }

    public Participante getParticipanteB() {
        return participanteB;
    }

    public void setParticipanteB(Participante participanteB) {
        this.participanteB = participanteB;
    }

    public Participante getGanador() {
        return ganador;
    }

    public void setGanador(Participante ganador) {
        this.ganador = ganador;
    }

    public Participante getPerdedor() {
        return perdedor;
    }

    public void setPerdedor(Participante perdedor) {
        this.perdedor = perdedor;
    }
}
