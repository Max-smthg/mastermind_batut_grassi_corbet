
package mastermind.modele;

import java.util.ArrayList;

public class VerificationJalon3 {

    public static void main(String[] args) {

        // Création du code secret
        Combinaison secret = new Combinaison("RBRV");

        // Création de l'historique
        ArrayList<Essai> historique = new ArrayList<>();

        // Les trois propositions
        String[] propositions = {"JJOO", "RRRR", "BRRR"};

        // Évaluation et stockage des essais
        for (String code : propositions) {

            Combinaison proposition = new Combinaison(code);

            Resultat resultat =
                    Evaluateur.evaluer(secret, proposition);

            Essai essai = new Essai(proposition, resultat);

            historique.add(essai);
        }

        // Affichage de l'historique
        for (int i = 0; i < historique.size(); i++) {

            Essai essai = historique.get(i);

            System.out.println(
                    essai.getProposition().getCode()
                    + " / "
                    + essai.getResultat().getBienPlaces()
                    + " / "
                    + essai.getResultat().getMalPlaces()
            );
        }

        // Vérification du deuxième essai
        System.out.println("Deuxième essai : "
                + historique.get(1).getProposition().getCode());
    }
}
