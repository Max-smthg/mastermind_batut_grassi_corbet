package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;

public class MainConsole {

    public static void afficherLigne(int numero, Essai essai) {
        System.out.print(numero + "\t");
        if (essai == null) {
            System.out.println(". . . .\t-\t-");
        } else {
            for (int i = 0; i < 4; i++) {
                System.out.print(essai.getProposition().couleurA(i) + " ");
            }
            System.out.println("\t" + essai.getResultat().getBienPlaces()
                    + "\t" + essai.getResultat().getMalPlaces());
        }
    }

    public static void afficherPlateau(Partie partie) {
        System.out.println();
        System.out.println("Essai\tProposition\tBP\tMP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Choix du secret, une seule fois, avant la boucle
        boolean demo = false;
        for (String arg : args) {
            if (arg.equals("-demo") || arg.equals("--demo") || arg.equals("–demo")) {
                demo = true;
            }
        }
        Combinaison secret = demo ? new Combinaison("RBRV")
                                  : Combinaison.tirer(new Random());

        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        while (true) {
            // 1. Afficher le plateau à chaque tour
            afficherPlateau(partie);
            System.out.println("Essais utilisés : " + partie.getNombreEssais()
                    + " sur " + Partie.MAX_ESSAIS);

            // 2. Fin de partie : message, secret, sortie de boucle
            if (partie.estTerminee()) {
                if ("gagnee".equals(partie.getEtat())) {
                    System.out.println("Victoire en " + partie.getNombreEssais()
                            + " essai(s) !");
                } else {
                    System.out.println("Perdu...");
                }
                System.out.println("Secret : " + partie.getSecretRevele());
                break;
            }

            // 3. Saisie d'une ligne entière
            System.out.println("Couleurs : R, B, V, J, O, M");
            System.out.print("Entrez quatre couleurs : ");
            if (!clavier.hasNextLine()) {
                System.out.println("Entrée fermée, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();

            // 4. Proposer : en cas de refus, expliquer et reprendre la boucle
            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
        }
        clavier.close();
    }
}