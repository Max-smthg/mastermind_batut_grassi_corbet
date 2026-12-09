package mastermind.modele;

import java.util.Random;
import java.util.ArrayList;

public class Verification {

    public static void main(String[] args) {

        // Test 1 : repérer les couleurs autorisées
        System.out.println(Combinaison.COULEURS.charAt(0));          // R
        System.out.println(Combinaison.COULEURS.charAt(5));          // M
        System.out.println(Combinaison.COULEURS.indexOf("B"));       // 1
        System.out.println(Combinaison.COULEURS.indexOf("M"));       // 5
        System.out.println(Combinaison.COULEURS.indexOf("X"));       // -1

        // Test 2 : accepter ou refuser
        System.out.println(Combinaison.estValide("r b r v"));  // true
        System.out.println(Combinaison.estValide("RRRR"));     // true
        System.out.println(Combinaison.estValide("RBR"));      // false
        System.out.println(Combinaison.estValide("RBRVX"));    // false
        System.out.println(Combinaison.estValide("R ?RV"));    // false
        System.out.println(Combinaison.estValide(""));         // false

        // Test 3 : lire les positions
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        for (int i = 0; i < 4; i++) {
            System.out.print(c.couleurA(i) + " ");               // R B R V
        }
        System.out.println();

        // Test 4 : reproduire un tirage
        Random r1 = new Random(12);
        Random r2 = new Random(12);
        Combinaison c1 = Combinaison.tirer(r1);
        Combinaison c2 = Combinaison.tirer(r2);
        System.out.println(c1.getCode().equals(c2.getCode()));   // true
        System.out.println(Combinaison.estValide(c1.getCode())); // true
        
        Combinaison secret = new Combinaison("RBRV");
        Combinaison proposition = new Combinaison("BRRR");
        Resultat resultat = Evaluateur.evaluer(secret, proposition);
        Essai essai = new Essai(proposition, resultat);
        
        System.out.println("Proposition : " + essai.getProposition().getCode());
        System.out.println("Bien places : " + essai.getResultat().getBienPlaces());
        System.out.println("Mal places : " + essai.getResultat().getMalPlaces());     
    }
}
