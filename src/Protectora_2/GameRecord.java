package Protectora_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    //Atributs
    private String usuari;
    private LocalDateTime dataHora;
    private int correcta;
    private int incorrecta;

    //Constructor

    public GameRecord(String usuari, int correcta, int incorrecta) {
        this.usuari = usuari;
        this.dataHora = LocalDateTime.now();
        this.correcta = correcta;
        this.incorrecta = incorrecta;
    }

    //Getters

    public String getUsuari() {
        return usuari;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public int getCorrecta() {
        return correcta;
    }

    public int getIncorrecta() {
        return incorrecta;
    }

    //Devolver
    @Override
    public String toString(){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] Jugador: %-15s | Correctes: %-2d | Incorrectes: %-2d", dataHora.format(dtf), usuari, correcta, incorrecta);
    }
}
