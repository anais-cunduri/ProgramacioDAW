package Protectora_2;

import java.util.Random;

public class BancPreguntes {
    //Atributs
    private Pregunta[] preguntesGat;
    private Pregunta[] preguntesGoss;

    public BancPreguntes() {
        inicialitzarGoss();
        inicialitzarGat();
    }

    private void inicialitzarGat() {
        preguntesGat = new Pregunta[20];
        String cat = "Necessitats diaries del teu gat";

        preguntesGat[0] = new Pregunta("Amb quina freqüència s'ha de canviar l'aigua d'un gat: ", cat, new Resposta[]{
                new Resposta('A', " Una vegada a la setmana", false),
                new Resposta('B', " Una vegada al dia", true),
                new Resposta('C', " Cada 3 o 4 dies", false),

        });
        preguntesGat[1] = new Pregunta("Per què és important incloure aliment humit en la dieta diària del gat? ", cat, new Resposta[]{
                new Resposta('A', " Per a netejar les seves dents de manera natural.", false),
                new Resposta('B', " Per a aportar la hidratació extra que el seu sistema renal necessita.", true),
                new Resposta('C', " Per a evitar que mastegui massa ràpid.", false),

        });
        preguntesGat[2] = new Pregunta("On s'ha de col·locar el plat de menjar en relació amb l'aigua i el sorral? ", cat, new Resposta[]{
                new Resposta('A', " Separat de la caixa de sorra i, preferiblement, a una certa distància de l'aigua.", true),
                new Resposta('B', " Just al costat de la caixa de sorra per a centralitzar les seves coses.", false),
                new Resposta('C', " Pegat a l'abeurador en el mateix plat doble.", false),

        });
        preguntesGat[3] = new Pregunta("Quin tipus d'alimentació és indispensable per a la salut digestiva i nutricional d'un gat? ", cat, new Resposta[]{
                new Resposta('A', " Una dieta basada exclusivament en verdures i cereals.", false),
                new Resposta('B', " Les restes de menjar casolà condimentat de la família.", false),
                new Resposta('C', " Una dieta completa equilibrada rica en proteïnes d'origen animal.", true),

        });
        preguntesGat[4] = new Pregunta("Què s'ha de fer amb les sobres de menjar humit que el gat no consumeix en unes hores? ", cat, new Resposta[]{
                new Resposta('A', " Retirar-les i tirar-les per a evitar proliferació de bacteris.", true),
                new Resposta('B', " Deixar-les en el plat fins que les hi acabi l'endemà.", false),
                new Resposta('C', " Barrejar-les amb aigua calenta per a servir-les-hi de nou.", false),

        });


    }

    private void inicialitzarGoss() {
        preguntesGoss = new Pregunta[20];
        String cat = "Com entrenar al teu goss";

        preguntesGoss[0] = new Pregunta("Quin és el mètode d'entrenament més efectiu i recomanat per especialistes en conducta canina? ", cat, new Resposta[]{
                new Resposta('A', " El càstig físic i els renys forts per a marcar dominància.", false),
                new Resposta('B', " El reforç positiu (premiar les conductes desitjades amb premis, carícies o joc).", true),
                new Resposta('C', " Ignorar al gos per complet fins que aprengui sol.", false),

        });
        preguntesGoss[1] = new Pregunta("Quan s'ha de lliurar el premi o recompensa al gos durant l'entrenament? ", cat, new Resposta[]{
                new Resposta('A', "  Immediatament (1 a 2 segons després) que realitzi l'acció correcta.", true),
                new Resposta('B', " 10 minuts després d'acabar la sessió.", false),
                new Resposta('C', " Al final del dia per a compensar el seu bon comportament general.", false),

        });
        preguntesGoss[2] = new Pregunta("Quant temps ha de durar idealment una sessió diària d'entrenament amb un gos? ", cat, new Resposta[]{
                new Resposta('A', " Entre 1 i 2 hores contínues sense interrupcions.", false),
                new Resposta('B', " Sessions curtes de 5 a 15 minuts, 1 o 2 vegades al dia.", true),
                new Resposta('C', " Mínim 30 minuts sense importar si el gos es mostra cansat o distret.", false),

        });
        preguntesGoss[3] = new Pregunta("Quina actitud ha de mantenir el guia o amo durant les sessions d'ensinistrament? ", cat, new Resposta[]{
                new Resposta('A', " Canviar les ordres i paraules constantment per a avaluar la seva intel·ligència.", false),
                new Resposta('B', " Paciència, consistència en els senyals i mantenir un to de veu ferma però amable.", true),
                new Resposta('C', " Cridar l'ordre repetidament si el gos no respon a la primera.", false),

        });
        preguntesGoss[4] = new Pregunta("Quin és l'objectiu principal de l'ús del clicker en l'entrenament caní? ", cat, new Resposta[]{
                new Resposta('A', " Marcar l'instant precís en què el gos fa el comportament correcte.", true),
                new Resposta('B', " Espantar al gos quan comet un error perquè no el repeteixi.", false),
                new Resposta('C', " Fer sonar un to relaxant perquè el gos s'adormi.", false),

        });

    }

    public Pregunta[] preguntesAleatories(int opcioCategoria, int quantitat) {

        Pregunta[] origen = (opcioCategoria == 1) ? preguntesGat : preguntesGoss;
        Pregunta[] seleccionades = new Pregunta[quantitat];

        Pregunta[] copia = origen.clone();
        Random rand = new Random();
        int longitudActual = copia.length;

        for (int i = 0; i < quantitat; i++) {
            int iniciAletori = rand.nextInt(origen.length);
            seleccionades[i] = preguntesGat[iniciAletori];

            copia[iniciAletori] = origen[iniciAletori - 1];
            longitudActual--;
        }
        return seleccionades;
    }

}
