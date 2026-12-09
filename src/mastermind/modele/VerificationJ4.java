package mastermind.modele;

public class VerificationJ4 {

    // Affiche une ligne sous la forme "BRRR / 1 / 2"
    static String ligne(Essai e) {
        return e.getProposition().getCode() + " / " + e.getResultat().getBienPlaces()
                + " / " + e.getResultat().getMalPlaces();
    }

    public static void main(String[] args) {
        // Test 1 : protéger le compteur et le secret
        Partie p1 = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p1.getSecretRevele());
        System.out.println(p1.proposer("XYZ") + " / " + p1.getNombreEssais());
        System.out.println(p1.proposer("b r r r") + " / " + p1.getNombreEssais());
        System.out.println(ligne(p1.getEssai(0)));
        System.out.println();

        // Test 2 : gagner au dixième essai
        Partie p2 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            p2.proposer("JJOO");
        }
        p2.proposer("RBRV");
        System.out.println(p2.getEtat() + " / " + p2.getNombreEssais() + " / " + p2.getSecretRevele());
        System.out.println(p2.proposer("JJOO") + " / " + p2.getNombreEssais());
        System.out.println(ligne(p2.getEssai(9)));
        System.out.println();

        // Test 3 : épuiser les essais
        Partie p3 = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p3.proposer("JJOO");
        }
        System.out.println(p3.getEtat() + " / " + p3.getNombreEssais() + " / " + p3.getSecretRevele());
        System.out.println(ligne(p3.getEssai(0)));
        System.out.println(ligne(p3.getEssai(9)));
    }
}

