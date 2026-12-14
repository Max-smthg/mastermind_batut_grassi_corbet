package mastermind.ihm;

/**
 *
 * @author PC
 */
public class MainGraphique {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(false).setVisible(true));
        boolean demo = args.length > 0 && "–demo".equals(args[0]);
    }

}
