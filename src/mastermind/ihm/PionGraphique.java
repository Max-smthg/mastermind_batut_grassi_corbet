package mastermind.ihm;
import javax.swing.*;
import java.awt.*;
public class PionGraphique extends JLabel {
public PionGraphique() {
super("", SwingConstants.CENTER);
setOpaque(true);
setPreferredSize(new Dimension(42, 30));
setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
afficher("");
}
public static Color fond(String code) {
switch (code) {
case "R": return new Color(200, 55, 68);
case "B": return new Color(40, 86, 200);
case "V": return new Color(40, 200, 89);
case "J": return new Color(255, 219, 114);
case "O": return new Color(255, 170, 0);
case "M": return new Color(114, 78, 135);
//case "W": return new Color(240,240,240);
//case "P": return new Color(255,175,175);
default: return Color.WHITE;
}
}
public static Color encre(String code) {
return code.isEmpty() || "J".equals(code) || "O".equals(code) || "W".equals(code)|| "P".equals(code)
? Color.BLACK : Color.WHITE;
}
public void afficher(String code) {
setText(code.isEmpty() ? "." : code);
setForeground(encre(code));
setBackground(fond(code));
}
}
