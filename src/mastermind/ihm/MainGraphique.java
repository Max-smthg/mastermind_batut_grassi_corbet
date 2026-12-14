package mastermind.ihm;

public class MainGraphique {

    public static void main(String[] args) {
        boolean demo = false;
        for (String arg : args) {
            if (arg.equals("-demo") || arg.equals("--demo") || arg.equals("–demo")) {
                demo = true;
            }
        }
        final boolean demoFinal = demo;
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demoFinal).setVisible(true));
    }
}