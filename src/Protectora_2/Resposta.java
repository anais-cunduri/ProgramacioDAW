package Protectora_2;

public class Resposta {

    //Atributs
    private char opcio;
    private String text;
    private boolean esCorrecte;

    //Constructor
    public Resposta(char opcio, String text, boolean esCorrecte) {
        this.opcio = Character.toUpperCase(opcio);
        this.text = text;
        this.esCorrecte = esCorrecte;
    }

    //Getters
    public char getOpcio() {
        return opcio;
    }

    public String getText() {
        return text;
    }

    public boolean isEsCorrecte() {
        return esCorrecte;
    }
}
