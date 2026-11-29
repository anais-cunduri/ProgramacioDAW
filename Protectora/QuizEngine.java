package Protectora;

import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {
    private BancoPreguntas banco;
    private ArrayList<GameRecord> historialJuegos;
    private Scanner scanner;

    // Mensajes configurables fácilmente
    private static final String MSG_RANGO_0_33 = "¡Hay mucho por aprender! Revisa los cuidados básicos para ser un gran amigo de las mascotas.";
    private static final String MSG_RANGO_34_66 = "¡Buen intento! Tienes conocimientos básicos, pero aún puedes aprender más sobre su bienestar.";
    private static final String MSG_RANGO_67_99 = "¡Muy bien! Demuestras un alto compromiso con la tenencia responsable de mascotas.";
    private static final String MSG_RANGO_100 = "¡Excelente! Eres un experto en cuidado animal y un verdadero defensor de la adopción.";

    public QuizEngine() {
        this.banco = new BancoPreguntas();
        this.historialJuegos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void iniciarPartida() {
        System.out.println("\n=======================================================");
        System.out.println("  ¡BIENVENIDO AL JUEGO DE TENENCIA RESPONSABLE! ");
        System.out.println("=======================================================");

        System.out.print("Introduce tu nombre de usuario: ");
        String usuario = scanner.nextLine().trim();
        while (usuario.isEmpty()) {
            System.out.print("El nombre no puede estar vacío. Reintenta: ");
            usuario = scanner.nextLine().trim();
        }

        int totalPreguntas = solicitarCantidadPreguntas();

        boolean jugarOtraVez = true;
        while (jugarOtraVez) {
            int categoria = solicitarCategoria();
            Pregunta[] preguntasPartida = banco.obtenerPreguntasAleatorias(categoria, totalPreguntas);

            int correctas = 0;
            int incorrectas = 0;

            System.out.println("\n--- INICIO DEL CUESTIONARIO ---");
            for (int i = 0; i < preguntasPartida.length; i++) {
                Pregunta p = preguntasPartida[i];
                System.out.printf("\nPregunta %d de %d [%s]:\n", (i + 1), totalPreguntas, p.getCategoria());
                System.out.println(p.getTexto());

                for (Respuesta r : p.getRespuestas()) {
                    System.out.printf("  %c) %s\n", r.getEtiqueta(), r.getTexto());
                }

                char respuestaUsuario = solicitarRespuestaValida();
                boolean esCorrecta = verificarRespuesta(p, respuestaUsuario);

                if (esCorrecta) {
                    System.out.println(">> ¡CORRECTO! Muy bien hecho.");
                    correctas++;
                } else {
                    System.out.println(">> INCORRECTO. Sigue aprendiendo.");
                    incorrectas++;
                }
            }
            GameRecord record = new GameRecord(usuario, correctas, incorrectas);
            historialJuegos.add(record);

            mostrarFeedback(correctas, totalPreguntas);

            jugarOtraVez = solicitarReinicio();
        }
    }

    private int solicitarCantidadPreguntas() {
        int cantidad = 0;
        while (cantidad < 5) {
            System.out.print("¿Cuántas preguntas deseas responder? (Mínimo 5): ");
            if (scanner.hasNextInt()) {
                cantidad = scanner.nextInt();
                if (cantidad < 5) {
                    System.out.println("[ERROR] Debe seleccionar al menos 5 preguntas.");
                }
            } else {
                System.out.println("[ERROR] Entrada inválida. Introduce un número entero.");
                scanner.next(); // Limpiar buffer
            }
        }
        scanner.nextLine(); // Limpiar salto de línea
        return cantidad;
    }

    private int solicitarCategoria() {
        int opcion = 0;
        while (opcion != 1 && opcion != 2) {
            System.out.println("\nSelecciona una categoría:");
            System.out.println("1. Cuidado y Entrenamiento de Perros");
            System.out.println("2. Necesidades Diarias y Cuidado de Gatos");
            System.out.print("Opción (1 o 2): ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                if (opcion != 1 && opcion != 2) {
                    System.out.println("[ERROR] Opción inválida. Selecciona 1 o 2.");
                }
            } else {
                System.out.println("[ERROR] Entrada inválida. Introduce un número.");
                scanner.next();
            }
        }
        scanner.nextLine();
        return opcion;
    }

    private char solicitarRespuestaValida() {
        while (true) {
            System.out.print("Tu respuesta (A/B/C): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() == 1) {
                char c = input.charAt(0);
                if (c == 'A' || c == 'B' || c == 'C') {
                    return c;
                }
            }
            System.out.println("[ERROR] Entrada no válida. Solo se permite 'A', 'B' o 'C'.");
        }
    }

    private boolean verificarRespuesta(Pregunta p, char opcionUsuario) {
        for (Respuesta r : p.getRespuestas()) {
            if (r.getEtiqueta() == opcionUsuario) {
                return r.esCorrecta();
            }
        }
        return false;
    }

    private void mostrarFeedback(int correctas, int total) {
        double porcentaje = ((double) correctas / total) * 100.0;
        System.out.println("\n=======================================================");
        System.out.println("                 RESUMEN DE LA PARTIDA ");
        System.out.println("=======================================================");
        System.out.printf("Preguntas Correctas  : %d / %d\n", correctas, total);
        System.out.printf("Preguntas Incorrectas: %d / %d\n", (total - correctas), total);
        System.out.printf("Porcentaje Aciertos  : %.2f%%\n", porcentaje);
        System.out.println("-------------------------------------------------------");

        if (porcentaje <= 33.0) {
            System.out.println("Mensaje: " + MSG_RANGO_0_33);
        } else if (porcentaje <= 66.0) {
            System.out.println("Mensaje: " + MSG_RANGO_34_66);
        } else if (porcentaje < 100.0) {
            System.out.println("Mensaje: " + MSG_RANGO_67_99);
        } else {
            System.out.println("Mensaje: " + MSG_RANGO_100);
        }
        System.out.println("=======================================================\n");
    }

    private boolean solicitarReinicio() {
        while (true) {
            System.out.print("¿Deseas volver a jugar? (S/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("S") || input.equals("SI")) {
                return true;
            } else if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println("[ERROR] Respuesta no válida. Escribe 'S' para Sí o 'N' para No.");
        }
    }

    public void mostrarEstadisticasFinales() {
        System.out.println("\n=======================================================");
        System.out.println("            HISTORIAL GLOBAL DE PARTIDAS               ");
        System.out.println("=======================================================");
        if (historialJuegos.isEmpty()) {
            System.out.println("No se registraron partidas.");
        } else {
            for (GameRecord record : historialJuegos) {
                System.out.println(record);
            }
        }
        System.out.println("=======================================================");
        System.out.println("¡Gracias por jugar y promover la adopción responsable!");
    }
}

