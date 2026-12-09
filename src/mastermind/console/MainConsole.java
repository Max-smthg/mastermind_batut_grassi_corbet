
package mastermind.console;

import mastermind.modele.Essai;

public class MainConsole {

    public static void afficherLigne(int numero, Essai essai) {

        // Affichage du numéro de l'essai
        System.out.print(numero + " ");

        // Si la ligne est vide
        if (essai == null) {
            System.out.println(". . . . - -");
        }

        // Si la ligne contient un essai
        else {

            for (int i = 0; i < 4; i++) {
                System.out.print(
                        essai.getProposition().couleurA(i) + " "
                );
            }

            System.out.println(
                    essai.getResultat().getBienPlaces()
                    + " "
                    + essai.getResultat().getMalPlaces()
            );
        }
    }

    public static void main(String[] args) {

        // Création du code secret
        mastermind.modele.Combinaison secret =
                new mastermind.modele.Combinaison("RBRV");

        // Création de l'historique
        java.util.ArrayList<Essai> historique =
                new java.util.ArrayList<>();

        String[] propositions = {"JJOO", "RRRR", "BRRR"};

        // Création des trois essais
        for (String code : propositions) {

            mastermind.modele.Combinaison proposition =
                    new mastermind.modele.Combinaison(code);

            mastermind.modele.Resultat resultat =
                    mastermind.modele.Evaluateur.evaluer(
                            secret, proposition
                    );

            historique.add(new Essai(proposition, resultat));
        }

        // Affichage des 10 lignes
        for (int i = 0; i < 10; i++) {

            if (i < historique.size()) {
                afficherLigne(i + 1, historique.get(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }
}
