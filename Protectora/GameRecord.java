package Protectora;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {

        private String usuario;
        private LocalDateTime fechaHora;
        private int correctas;
        private int incorrectas;

        public GameRecord(String usuario, int correctas, int incorrectas) {
            this.usuario = usuario;
            this.fechaHora = LocalDateTime.now();
            this.correctas = correctas;
            this.incorrectas = incorrectas;
        }

        public String getUsuario() {
            return usuario;
        }

        public LocalDateTime getFechaHora() {
            return fechaHora;
        }

        public int getCorrectas() {
            return correctas;
        }

        public int getIncorrectas() {
            return incorrectas;
        }

        @Override
        public String toString() {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            return String.format("[%s] Jugador: %-15s | Correctas: %-2d | Incorrectas: %-2d",
                    fechaHora.format(fmt), usuario, correctas, incorrectas);
        }
    }
