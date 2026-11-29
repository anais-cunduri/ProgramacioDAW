package Protectora;

public class Main {
    public static void main(String[] args) {
        QuizEngine juego = new QuizEngine();

        // Ejecución del flujo principal
        juego.iniciarPartida();

        // Al terminar todas las partidas, mostrar el historial de la sesión
        juego.mostrarEstadisticasFinales();
    }
}
