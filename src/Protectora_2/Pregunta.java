package Protectora_2;

public class Pregunta {

    //Atributs
    private String text;
    private String categoria;

    //Array de les tres opcions A,B o C
    private Resposta[] respostas;

    //Constructor
    public Pregunta(String text, String categoria, Resposta[] respostas) {
        this.text = text;
        this.categoria = categoria;
        this.respostas = respostas;
    }

    //Getters


    public String getText() {
        return text;
    }

    public String getCategoria() {
        return categoria;
    }

    public Resposta[] getRespostas() {
        return respostas;
    }
}
