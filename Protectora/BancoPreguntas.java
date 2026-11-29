package Protectora;

import java.util.Random;

public class BancoPreguntas {
    private Pregunta[] preguntasPerros;
    private Pregunta[] preguntasGatos;

    public BancoPreguntas() {
        inicializarPerros();
        inicializarGatos();
    }

    private void inicializarPerros() {
        preguntasPerros = new Pregunta[20];
        String cat = "Cuidado y Entrenamiento de Perros";

        preguntasPerros[0] = new Pregunta("¿Con qué frecuencia mínima debe pasear un perro adulto?", cat, new Respuesta[]{
                new Respuesta('A', "Una vez a la semana", false),
                new Respuesta('B', "2 a 3 veces al día", true),
                new Respuesta('C', "Solo cuando haga buen tiempo", false)
        });
        preguntasPerros[1] = new Pregunta("¿Qué alimento es ALTAMENTE tóxico para los perros?", cat, new Respuesta[]{
                new Respuesta('A', "Manzana sin semillas", false),
                new Respuesta('B', "Chocolate", true),
                new Respuesta('C', "Arroz cocido", false)
        });
        preguntasPerros[2] = new Pregunta("¿Cuál es la mejor forma de educar a un cachorro?", cat, new Respuesta[]{
                new Respuesta('A', "Refuerzo positivo (premios y caricias)", true),
                new Respuesta('B', "Castigos físicos", false),
                new Respuesta('C', "Ignorarlo siempre", false)
        });
        preguntasPerros[3] = new Pregunta("¿Por qué es vital la identificación (microchip y placa)?", cat, new Respuesta[]{
                new Respuesta('A', "Para que se vea bonito", false),
                new Respuesta('B', "Es obligatorio por ley y ayuda a recuperarlo si se pierde", true),
                new Respuesta('C', "No es necesario", false)
        });
        preguntasPerros[4] = new Pregunta("¿Qué beneficio principal tiene la adopción frente a la compra?", cat, new Respuesta[]{
                new Respuesta('A', "Salvas una vida y luchas contra el abandono", true),
                new Respuesta('B', "Te regalan ropa gratis", false),
                new Respuesta('C', "Los perros comprados no enferman", false)
        });
        preguntasPerros[5] = new Pregunta("¿Cada cuánto tiempo se debe vacunar y desparasitar a un perro?", cat, new Respuesta[]{
                new Respuesta('A', "Nunca", false),
                new Respuesta('B', "Según el calendario estipulado por el veterinario", true),
                new Respuesta('C', "Solo una vez en su vida", false)
        });
        preguntasPerros[6] = new Pregunta("¿Qué debes hacer si tu perro hace sus necesidades en la calle?", cat, new Respuesta[]{
                new Respuesta('A', "Dejarlo ahí", false),
                new Respuesta('B', "Recogerlo con una bolsa y tirarlo al contenedor", true),
                new Respuesta('C', "Taparlo con hojas", false)
        });
        preguntasPerros[7] = new Pregunta("¿Por qué es importante la esterilización?", cat, new Respuesta[]{
                new Respuesta('A', "Previene camadas no deseadas y problemas de salud", true),
                new Respuesta('B', "Hace que el perro no crezca", false),
                new Respuesta('C', "Es solo un gasto innecesario", false)
        });
        preguntasPerros[8] = new Pregunta("¿Qué elemento NO debe faltar en el plato de tu perro?", cat, new Respuesta[]{
                new Respuesta('A', "Refresco", false),
                new Respuesta('B', "Agua limpia y fresca todo el día", true),
                new Respuesta('C', "Leche de vaca enriquecida", false)
        });
        preguntasPerros[9] = new Pregunta("¿Cómo debes actuar si tu perro tiene miedo a los truenos?", cat, new Respuesta[]{
                new Respuesta('A', "Gritarle para que se calme", false),
                new Respuesta('B', "Proporcionarle un refugio seguro y actuar con calma", true),
                new Respuesta('C', "Obligarlo a salir a la calle", false)
        });
        preguntasPerros[10] = new Pregunta("¿Qué juguete es peligroso si se traga?", cat, new Respuesta[]{
                new Respuesta('A', "Pelotas de tenis despeluchadas o pequeñas", true),
                new Respuesta('B', "Juguetes de caucho resistente para perros", false),
                new Respuesta('C', "Kongs homologados", false)
        });
        preguntasPerros[11] = new Pregunta("¿Es recomendable dejar a un perro dentro del coche en verano?", cat, new Respuesta[]{
                new Respuesta('A', "Sí, si se dejan las ventanas 1cm abiertas", false),
                new Respuesta('B', "Jamás, puede sufrir un golpe de calor mortal en minutos", true),
                new Respuesta('C', "Sí, si son menos de 30 minutos", false)
        });
        preguntasPerros[12] = new Pregunta("¿Qué hacer antes de adoptar un perro?", cat, new Respuesta[]{
                new Respuesta('A', "Evaluar si el espacio, tiempo y presupuesto son adecuados", true),
                new Respuesta('B', "Comprar ropa de perro", false),
                new Respuesta('C', "Adoptar sin consultar a la familia", false)
        });
        preguntasPerros[13] = new Pregunta("¿Por qué cepillar el pelo de tu perro?", cat, new Respuesta[]{
                new Respuesta('A', "Para eliminar pelo muerto y revisar su piel", true),
                new Respuesta('B', "Para cambiarle el color de pelo", false),
                new Respuesta('C', "Solo si es perro de concurso", false)
        });
        preguntasPerros[14] = new Pregunta("¿Qué síntoma requiere atención veterinaria urgente?", cat, new Respuesta[]{
                new Respuesta('A', "Dormir por la tarde", false),
                new Respuesta('B', "Vómitos continuos o letargo severo", true),
                new Respuesta('C', "Ladrar cuando suena el timbre", false)
        });
        preguntasPerros[15] = new Pregunta("¿Los perros viejos (senior) pueden aprender cosas nuevas?", cat, new Respuesta[]{
                new Respuesta('A', "No, no aprenden nada", false),
                new Respuesta('B', "Sí, con paciencia y buen estímulo", true),
                new Respuesta('C', "Solo si son de raza pura", false)
        });
        preguntasPerros[16] = new Pregunta("¿Qué implica el compromiso de adoptar a un perro?", cat, new Respuesta[]{
                new Respuesta('A', "Un compromiso de 10 a 15 años de cuidarlo", true),
                new Respuesta('B', "Jugar solo cuando es cachorro", false),
                new Respuesta('C', "Devolverlo en vacaciones", false)
        });
        preguntasPerros[17] = new Pregunta("¿Qué es la masa muscular de un perro y cómo se mantiene?", cat, new Respuesta[]{
                new Respuesta('A', "Se mantiene con paseos, ejercicio y buena dieta", true),
                new Respuesta('B', "Se mantiene dejándolo dormir todo el día", false),
                new Respuesta('C', "Dándole suplementos humanos", false)
        });
        preguntasPerros[18] = new Pregunta("¿Es adecuado regalar perros en Navidad como si fueran juguetes?", cat, new Respuesta[]{
                new Respuesta('A', "Sí, es el mejor regalo sorpresa", false),
                new Respuesta('B', "No, los animales son seres vivos, no objetos", true),
                new Respuesta('C', "Sí, si se envuelven en una caja", false)
        });
        preguntasPerros[19] = new Pregunta("¿Qué tipo de correa es preferible para pasear?", cat, new Respuesta[]{
                new Respuesta('A', "Correa fija cómoda o arnés en Y", true),
                new Respuesta('B', "Cadena pesada de castigo", false),
                new Respuesta('C', "Sin correa siempre", false)
        });

    }

    private void inicializarGatos() {
        preguntasGatos = new Pregunta[20];
        String cat = "Necesidades Diarias y Cuidado de Gatos";

        preguntasGatos[0] = new Pregunta("¿Dónde debe colocarse el arenero del gato?", cat, new Respuesta[]{
                new Respuesta('A', "Al lado de su plato de comida", false),
                new Respuesta('B', "En un lugar tranquilo, ventilado y alejado del alimento", true),
                new Respuesta('C', "En el balcón sin protección", false)
        });
        preguntasGatos[1] = new Pregunta("¿Por qué los gatos necesitan rascadores?", cat, new Respuesta[]{
                new Respuesta('A', "Para afilar uñas, estirarse y marcar territorio", true),
                new Respuesta('B', "Solo para decorar la casa", false),
                new Respuesta('C', "Para morderlos al comer", false)
        });
        preguntasGatos[2] = new Pregunta("¿Es necesario proteger ventanas y balcones con redes si tienes gato?", cat, new Respuesta[]{
                new Respuesta('A', "No, los gatos siempre caen de pie", false),
                new Respuesta('B', "Sí, para evitar el síndrome del gato paracaidista (caídas graves)", true),
                new Respuesta('C', "Solo si el piso es un 10º piso", false)
        });
        preguntasGatos[3] = new Pregunta("¿Qué líquido NO es recomendable dar a un gato adulto?", cat, new Respuesta[]{
                new Respuesta('A', "Agua fresca", false),
                new Respuesta('B', "Leche de vaca (produce intolerancia a la lactosa)", true),
                new Respuesta('C', "Caldos sin sal ni cebolla", false)
        });
        preguntasGatos[4] = new Pregunta("¿Por qué es importante adoptar gatos en protectoras o refugios?", cat, new Respuesta[]{
                new Respuesta('A', "Das una oportunidad a animales abandonados y sobrepoblados", true),
                new Respuesta('B', "Porque así vienen ya adiestrados para dar la pata", false),
                new Respuesta('C', "Para que te los lleven a domicilio gratis", false)
        });
        preguntasGatos[5] = new Pregunta("¿Qué significa que un gato mueva la cola rápidamente de lado a lado?", cat, new Respuesta[]{
                new Respuesta('A', "Está muy feliz", false),
                new Respuesta('B', "Está molesto, estresado o concentrado en cazar", true),
                new Respuesta('C', "Tiene sueño", false)
        });
        preguntasGatos[6] = new Pregunta("¿Cada cuánto se debe limpiar la caja de arena?", cat, new Respuesta[]{
                new Respuesta('A', "Retirar heces diariamente", true),
                new Respuesta('B', "Una vez al mes", false),
                new Respuesta('C', "Solo cuando huela mal la casa", false)
        });
        preguntasGatos[7] = new Pregunta("¿Qué planta es EXTREMADAMENTE tóxica para los gatos?", cat, new Respuesta[]{
                new Respuesta('A', "Hierba gatera (Catnip)", false),
                new Respuesta('B', "Lirios (Lily)", true),
                new Respuesta('C', "Cactus de navidad", false)
        });
        preguntasGatos[8] = new Pregunta("¿Cómo absorbe agua principalmente un gato doméstico?", cat, new Respuesta[]{
                new Respuesta('A', "A través de su alimento húmedo y fuentes de agua", true),
                new Respuesta('B', "Bebiendo solo de charcos", false),
                new Respuesta('C', "No necesitan beber agua", false)
        });
        preguntasGatos[9] = new Pregunta("¿Por qué es vital esterilizar a los gatos de calle o de casa?", cat, new Respuesta[]{
                new Respuesta('A', "Evita camadas indeseadas, marcaje y peleas", true),
                new Respuesta('B', "Para que no maúllen nunca", false),
                new Respuesta('C', "Para que duerman 24 horas", false)
        });
        preguntasGatos[10] = new Pregunta("¿Un gato que no sale de casa necesita microchip?", cat, new Respuesta[]{
                new Respuesta('A', "No, porque jamás se escapará", false),
                new Respuesta('B', "Sí, por ley y por si sufre un escape accidental", true),
                new Respuesta('C', "Solo si viaja en avión", false)
        });
        preguntasGatos[11] = new Pregunta("¿Qué es el 'enrichment' o enriquecimiento ambiental para gatos?", cat, new Respuesta[]{
                new Respuesta('A', "Ponerle música clásica 24/7", false),
                new Respuesta('B', "Adaptar la casa con alturas, juguetes y escondites", true),
                new Respuesta('C', "Comprarle ropa cara", false)
        });
        preguntasGatos[12] = new Pregunta("¿Es verdad que el gato es un animal 100% independiente que no requiere atención?", cat, new Respuesta[]{
                new Respuesta('A', "Falso, requieren afecto, juego diario y cuidados de salud", true),
                new Respuesta('B', "Verdadero, se cuidan totalmente solos", false),
                new Respuesta('C', "Solo requieren comida 1 vez por semana", false)
        });
        preguntasGatos[13] = new Pregunta("¿Qué hacer si tu gato deja de usar su arenero repentinamente?", cat, new Respuesta[]{
                new Respuesta('A', "Regañarle fuertemente", false),
                new Respuesta('B', "Consultar al veterinario (posible infección urinaria o estrés)", true),
                new Respuesta('C', "Quitarle el arenero", false)
        });
        preguntasGatos[14] = new Pregunta("¿Por qué los gatos se acicalan tanto?", cat, new Respuesta[]{
                new Respuesta('A', "Para mantenerse limpios, regular temperatura y calmarse", true),
                new Respuesta('B', "Porque están aburridos", false),
                new Respuesta('C', "Para quitarse el protector solar", false)
        });
        preguntasGatos[15] = new Pregunta("¿Qué produce el juego diario con varitas o plumas en el gato?", cat, new Respuesta[]{
                new Respuesta('A', "Satisface su instinto cazador y evita el estrés", true),
                new Respuesta('B', "Lo vuelve agresivo", false),
                new Respuesta('C', "No le aporta nada", false)
        });
        preguntasGatos[16] = new Pregunta("¿Qué hacer si encuentras una camada de gatitos recién nacidos en la calle?", cat, new Respuesta[]{
                new Respuesta('A', "Quitarlos de inmediato sin observar", false),
                new Respuesta('B', "Observar a distancia si la madre está cerca antes de intervenir", true),
                new Respuesta('C', "Bañarlos con agua fría", false)
        });
        preguntasGatos[17] = new Pregunta("¿Es adecuado desglosar (quitar las uñas) a un gato?", cat, new Respuesta[]{
                new Respuesta('A', "Sí, para que no dañe los muebles", false),
                new Respuesta('B', "No, es una mutilación dolorosa e ilegal en muchos sitios", true),
                new Respuesta('C', "Sí, si se hace de cachorro", false)
        });
        preguntasGatos[18] = new Pregunta("¿Qué tipo de alimentación es esencial para un gato?", cat, new Respuesta[]{
                new Respuesta('A', "Carnívoro estricto (alto contenido en proteína animal)", true),
                new Respuesta('B', "Dieta vegetariana o vegana", false),
                new Respuesta('C', "Basada en frutas y granos", false)
        });
        preguntasGatos[19] = new Pregunta("¿Cuál es la edad promedio que puede alcanzar un gato bien cuidado?", cat, new Respuesta[]{
                new Respuesta('A', "5 a 8 años", false),
                new Respuesta('B', "15 a 20 años", true),
                new Respuesta('C', "30 a 40 años", false)
        });
    }
    public Pregunta[] obtenerPreguntasAleatorias(int opcionCategoria, int cantidad) {
        Pregunta[] origen = (opcionCategoria == 1) ? preguntasPerros : preguntasGatos;
        Pregunta[] seleccionadas = new Pregunta[cantidad];

        // Copia local para evitar repetir preguntas dentro de la misma partida
        Pregunta[] copia = origen.clone();
        Random rand = new Random();
        int longitudActual = copia.length;

        for (int i = 0; i < cantidad; i++) {
            int indexAleatorio = rand.nextInt(longitudActual);
            seleccionadas[i] = copia[indexAleatorio];

            // Reemplazar el elemento seleccionado con el último disponible para no repetir
            copia[indexAleatorio] = copia[longitudActual - 1];
            longitudActual--;
        }

        return seleccionadas;
    }
}