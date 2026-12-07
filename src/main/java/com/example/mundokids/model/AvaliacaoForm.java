package com.example.mundokids.model;

public class AvaliacaoForm {

    private String q0;
    private String q1;
    private String q2;
    private String q3;
    private String comentario;
    private String tipo;

    public String getQ0() { return q0; }
    public void setQ0(String q0) { this.q0 = q0; }
    public String getQ1() { return q1; }
    public void setQ1(String q1) { this.q1 = q1; }
    public String getQ2() { return q2; }
    public void setQ2(String q2) { this.q2 = q2; }
    public String getQ3() { return q3; }
    public void setQ3(String q3) { this.q3 = q3; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean isCompleta() {
        return q0 != null && q1 != null && q2 != null && q3 != null;
    }
}
