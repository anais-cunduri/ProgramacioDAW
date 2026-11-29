package Protectora;

public class Pregunta {
    private String texto;
    private String categoria;
    private Respuesta[] respuestas; // Array de 3 opciones

    public Pregunta(String texto, String categoria, Respuesta[] respuestas) {
        this.texto = texto;
        this.categoria = categoria;
        this.respuestas = respuestas;
    }

    public String getTexto() {
        return texto; }
    public String getCategoria() {
        return categoria; }
    public Respuesta[] getRespuestas() {
        return respuestas; }
}
