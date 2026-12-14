/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mastermind.ihm;

import javax.swing.*;
import java.awt.GridLayout;
import mastermind.modele.*;

/**
 *
 * @author PC
 */
public class FenetreJeu extends javax.swing.JFrame {

    private Partie partie;
    private final StringBuilder brouillon = new StringBuilder();
    private final LigneGraphique[] lignes = new LigneGraphique[Partie.MAX_ESSAIS];
    private final PionGraphique[] apercu = new PionGraphique[4];
    private final JButton[] boutonsCouleur = new JButton[Combinaison.COULEURS.length()];
    private final boolean demonstration;

    private void construireComposants() {
        zonePlateau.setLayout(new GridLayout(lignes.length + 1, 1, 0, 3));
        JPanel entete = new JPanel(new GridLayout(1, 7, 4, 0));
        for (String titre : new String[]{"Essai", "P1", "P2", "P3", "P4", "BP", "MP"}) {
            entete.add(new JLabel(titre, SwingConstants.CENTER));
        }
        zonePlateau.add(entete);
        for (int i = 0; i < lignes.length; i++) {
            lignes[i] = new LigneGraphique(i + 1);
            zonePlateau.add(lignes[i]);
        }
        zoneBrouillon.setLayout(new GridLayout(1, 4, 3, 0));
        for (int i = 0; i < apercu.length; i++) {
            apercu[i] = new PionGraphique();
            zoneBrouillon.add(apercu[i]);
        }
        zoneCouleurs.setLayout(new GridLayout(2, 4, 3, 3));
        for (int i = 0; i < boutonsCouleur.length; i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            JButton bouton = new JButton(code);
            bouton.setBackground(PionGraphique.fond(code));
            bouton.setForeground(PionGraphique.encre(code));
            bouton.setOpaque(true);
            bouton.addActionListener(e -> ajouter(code));
            boutonsCouleur[i] = bouton;
            zoneCouleurs.add(bouton);
        }
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetreJeu.class.getName());

    private void actualiser() {
        int n = partie.getNombreEssais();
        boolean fini = partie.estTerminee();
        for (int i = 0; i < lignes.length; i++) {
            lignes[i].afficher(i < n ? partie.getEssai(i) : null);
        }
        for (int i = 0; i < apercu.length; i++) {
            String code = i < brouillon.length()
                    ? brouillon.substring(i, i + 1) : "";
            apercu[i].afficher(code);
        }
        for (JButton bouton : boutonsCouleur) {
            bouton.setEnabled(!fini && brouillon.length() < 4);
        }
        btnRetirer.setEnabled(!fini && brouillon.length() > 0);
        btnValider.setEnabled(!fini && brouillon.length() == 4);
        btnRejouer.setEnabled(fini);
        lblSecret.setText("Secret : " + partie.getSecretRevele());
        if (!fini) {
            lblEtat.setText("Essai " + (n + 1) + " sur " + Partie.MAX_ESSAIS);
        } else if ("gagnee".equals(partie.getEtat())) {
            lblEtat.setText("Victoire en " + n + " essai(s)");
        } else {
            lblEtat.setText("Perdu en " + n + " essais");
        }
    }

    private void ajouter(String code) {
        if (partie.estTerminee() || brouillon.length() >= 4) {
            return;
        }
        brouillon.append(code);
        actualiser();
    }

    private void retirer() {
        if (partie.estTerminee() || brouillon.length() == 0) {
            return;
        }
        brouillon.deleteCharAt(brouillon.length() - 1);
        actualiser();
    }

    private void nouvellePartie() {
        Combinaison secret = demonstration ? new Combinaison("RBRV")
                : Combinaison.tirer(new java.util.Random());
        partie = new Partie(secret);
        brouillon.setLength(0);
        actualiser();
    }

    /**
     * Creates new form FenetreJeu
     */
    public FenetreJeu() {
        this(false);
    }

    public FenetreJeu(boolean demonstration) {
        this.demonstration = demonstration;
        initComponents();
        construireComposants();
        installerRaccourcis(); 
        nouvellePartie();
        pack();
        setLocationRelativeTo(null);
    }

    private void afficherRegles() {
        String texte = "<html><body style='width: 300px'>"
                + "<b>Comment lire la réponse</b><br><br>"
                + "<b>BP</b> (bien placés) : un pion a la bonne couleur "
                + "à la bonne position.<br>"
                + "<b>MP</b> (mal placés) : un pion a une couleur présente "
                + "dans le secret, mais à une autre position. "
                + "Chaque pion du secret ne compte qu'une fois.<br><br>"
                + "<b>Exemple</b> : secret R B R V, proposition B R R R.<br>"
                + "Le R en position 3 est bien placé. Le B et un seul des "
                + "autres R sont mal placés. Réponse : <b>1 BP, 2 MP</b>.<br><br>"
                + "<b>Raccourcis</b> : touches R, B, V, J, O, M pour ajouter un pion, "
                + "Retour arrière pour retirer, Entrée pour valider, F1 pour cette aide."
                + "</body></html>";
        JOptionPane.showMessageDialog(this, texte, "Aide",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void valider() {
        boolean accepte = partie.proposer(brouillon.toString());
        if (accepte) {
            brouillon.setLength(0);
        }
        actualiser();
        if (accepte && partie.estTerminee()) {
            annoncerFin();
        }
    }

    private void annoncerFin() {
        final String message;
        final String titre;
        if ("gagnee".equals(partie.getEtat())) {
            titre = "Victoire";
            message = "Bravo ! Secret trouvé en " + partie.getNombreEssais()
                    + " essai(s).\nSecret : " + partie.getSecretRevele();
        } else {
            titre = "Perdu";
            message = "Les " + Partie.MAX_ESSAIS + " essais sont épuisés.\n"
                    + "Le secret était : " + partie.getSecretRevele();
        }
        SwingUtilities.invokeLater(()
                -> JOptionPane.showMessageDialog(this, message, titre,
                        JOptionPane.INFORMATION_MESSAGE));
    }

    private void installerRaccourcis() {
        InputMap touches = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actions = getRootPane().getActionMap();

        // R, B, V, J, O, M : ajouter un pion
        for (int i = 0; i < Combinaison.COULEURS.length(); i++) {
            final String code = String.valueOf(Combinaison.COULEURS.charAt(i));
            int touche = java.awt.event.KeyEvent.getExtendedKeyCodeForChar(code.charAt(0));
            touches.put(KeyStroke.getKeyStroke(touche, 0), "ajouter" + code);
            actions.put("ajouter" + code, new AbstractAction() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    ajouter(code);
                }
            });
        }

        // Retour arrière : retirer le dernier pion
        touches.put(KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_BACK_SPACE, 0), "retirer");
        actions.put("retirer", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                retirer();
            }
        });

        // Entrée : valider (seulement si le bouton Valider est actif)
        touches.put(KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ENTER, 0), "valider");
        actions.put("valider", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                if (btnValider.isEnabled()) {
                    valider();
                }
            }
        });

        // F1 : aide
        touches.put(KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F1, 0), "aide");
        actions.put("aide", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                afficherRegles();
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        zonePlateau = new javax.swing.JPanel();
        zoneCouleurs = new javax.swing.JPanel();
        zoneBrouillon = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblEtat = new javax.swing.JLabel();
        lblSecret = new javax.swing.JLabel();
        btnRetirer = new javax.swing.JButton();
        btnValider = new javax.swing.JButton();
        btnRejouer = new javax.swing.JButton();
        Regles = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Mastermind");
        setBackground(new java.awt.Color(255, 255, 255));

        zonePlateau.setBackground(new java.awt.Color(0, 0, 0));
        zonePlateau.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));

        javax.swing.GroupLayout zonePlateauLayout = new javax.swing.GroupLayout(zonePlateau);
        zonePlateau.setLayout(zonePlateauLayout);
        zonePlateauLayout.setHorizontalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );
        zonePlateauLayout.setVerticalGroup(
            zonePlateauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );

        zoneCouleurs.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout zoneCouleursLayout = new javax.swing.GroupLayout(zoneCouleurs);
        zoneCouleurs.setLayout(zoneCouleursLayout);
        zoneCouleursLayout.setHorizontalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );
        zoneCouleursLayout.setVerticalGroup(
            zoneCouleursLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout zoneBrouillonLayout = new javax.swing.GroupLayout(zoneBrouillon);
        zoneBrouillon.setLayout(zoneBrouillonLayout);
        zoneBrouillonLayout.setHorizontalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        zoneBrouillonLayout.setVerticalGroup(
            zoneBrouillonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jLabel1.setText("Couleurs");

        jLabel2.setText("Brouillon");

        lblEtat.setText("lbletat");

        lblSecret.setText("lblsecret");

        btnRetirer.setText("Retirer le dernier");
        btnRetirer.addActionListener(this::btnRetirerActionPerformed);

        btnValider.setText("Valider");
        btnValider.addActionListener(this::btnValiderActionPerformed);

        btnRejouer.setText("Rejouer");
        btnRejouer.addActionListener(this::btnRejouerActionPerformed);

        Regles.setText("Règles");
        Regles.addActionListener(this::ReglesActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(zonePlateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(zoneCouleurs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(zoneBrouillon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(124, 124, 124)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblSecret, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1)
                                    .addComponent(lblEtat, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnRejouer)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnRetirer)
                                        .addGap(31, 31, 31)
                                        .addComponent(btnValider)))
                                .addContainerGap())
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 105, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(117, 117, 117))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(Regles)
                                        .addContainerGap())))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(zonePlateau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Regles)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEtat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSecret)
                .addGap(58, 58, 58)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zoneCouleurs, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(zoneBrouillon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRetirer)
                    .addComponent(btnValider))
                .addGap(34, 34, 34)
                .addComponent(btnRejouer)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void btnRetirerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetirerActionPerformed
        retirer();
    }//GEN-LAST:event_btnRetirerActionPerformed

    private void btnValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderActionPerformed
        valider();
    }//GEN-LAST:event_btnValiderActionPerformed

    private void btnRejouerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRejouerActionPerformed
        nouvellePartie();
    }//GEN-LAST:event_btnRejouerActionPerformed

    private void ReglesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReglesActionPerformed
        afficherRegles();

    }//GEN-LAST:event_ReglesActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetreJeu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Regles;
    private javax.swing.JButton btnRejouer;
    private javax.swing.JButton btnRetirer;
    private javax.swing.JButton btnValider;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblEtat;
    private javax.swing.JLabel lblSecret;
    private javax.swing.JPanel zoneBrouillon;
    private javax.swing.JPanel zoneCouleurs;
    private javax.swing.JPanel zonePlateau;
    // End of variables declaration//GEN-END:variables
}
