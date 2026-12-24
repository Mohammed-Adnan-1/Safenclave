import java.awt.*;

import javax.swing.*;

public class frmMain extends JFrame {

private JButton btnEnc, btnDec, btnExit;

public frmMain() {

setTitle("RSA File Encryptor (ENC2)");

setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

setSize(420, 240);

setLocationRelativeTo(null);

// Gradient background panel

setContentPane(new GradientPanel(new Color(60,120,200), new Color(30,30,60)));

setLayout(null);

Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

btnEnc = new JButton("🔒 Encrypt File");

btnEnc.setFont(btnFont);

btnEnc.setBounds(110, 40, 200, 40);

add(btnEnc);

btnDec = new JButton("🔓 Decrypt File");

btnDec.setFont(btnFont);

btnDec.setBounds(110, 95, 200, 40);

add(btnDec);

btnExit = new JButton("❌ Exit");

btnExit.setFont(btnFont);

btnExit.setBounds(110, 150, 200, 40);

add(btnExit);

btnEnc.addActionListener(e -> new frmEnc().setVisible(true));

btnDec.addActionListener(e -> new frmDec().setVisible(true));

btnExit.addActionListener(e -> System.exit(0));

}

// Simple gradient panel (no dependencies)

static class GradientPanel extends JPanel {

private final Color top, bottom;

GradientPanel(Color top, Color bottom) { this.top = top; this.bottom = bottom; }

@Override protected void paintComponent(Graphics g) {

super.paintComponent(g);

Graphics2D g2 = (Graphics2D) g.create();

g2.setPaint(new GradientPaint(0, 0, top, 0, getHeight(), bottom));

g2.fillRect(0, 0, getWidth(), getHeight());

g2.dispose();

}

}

public static void main(String[] args) {

SwingUtilities.invokeLater(() -> new frmMain().setVisible(true));

}

} 