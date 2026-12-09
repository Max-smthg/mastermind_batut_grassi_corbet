package mastermind.modele;

public class VerificationJalon2 {

    private static void tester(String secret, String proposition,
                               int bpAttendu, int mpAttendu) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret),
                                        new Combinaison(proposition));
        boolean ok = r.getBienPlaces() == bpAttendu
                  && r.getMalPlaces() == mpAttendu;
        System.out.println(secret + " / " + proposition + " -> ("
                + r.getBienPlaces() + "," + r.getMalPlaces() + ") "
                + (ok ? "OK" : "ERREUR, attendu (" + bpAttendu + "," + mpAttendu + ")"));
    }

    public static void main(String[] args) {

        System.out.println("--- Tableau de régression ---");
        tester("RBRV", "RBRV", 4, 0);
        tester("RBRV", "JJOO", 0, 0);
        tester("RBRV", "RRRR", 2, 0);
        tester("RBRV", "BRRR", 1, 2);
        tester("RBRV", "BRVR", 0, 4);
        tester("RBVJ", "BBOO", 1, 0);
        tester("RRBB", "BBRR", 0, 4);
        tester("RRRR", "RBBB", 1, 0);
        tester("RBVJ", "RBVM", 3, 0);

        System.out.println("--- Un seul bleu disponible ---");
        tester("RBVJ", "BBOO", 1, 0);
        tester("RBVJ", "OBOO", 1, 0);

        System.out.println("--- Enchaîner les appels ---");
        tester("RBRV", "BRRR", 1, 2);
        tester("RBRV", "JJOO", 0, 0);
        tester("RBRV", "BRRR", 1, 2);
        
        
    }
}