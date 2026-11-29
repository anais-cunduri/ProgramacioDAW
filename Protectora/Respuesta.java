package Protectora;

public class Respuesta {
    private char etiqueta; // 'A', 'B' o 'C'
    private String texto;
    private boolean esCorrecta;

    public Respuesta(char etiqueta, String texto, boolean esCorrecta) {
        this.etiqueta = Character.toUpperCase(etiqueta);
        this.texto = texto;
        this.esCorrecta = esCorrecta;
    }

    public char getEtiqueta() { return etiqueta; }
    public String getTexto() { return texto; }
    public boolean esCorrecta() { return esCorrecta; }
}
