import java.awt.*;

import java.io.File;

import java.security.KeyPair;

import javax.swing.*;

public class frmEnc extends JFrame {

private JTextField txtFile;

private JButton btnBrowse, btnEncrypt, btnClose;

public frmEnc() {

setTitle("Encrypt File (ENC2)");

setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

setSize(520, 230);

setLocationRelativeTo(null);

setContentPane(new frmMain.GradientPanel(new Color(40,90,160), new Color(20,20,40)));

setLayout(null);

JLabel lbl = new JLabel("Select file to encrypt:");

lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));

lbl.setForeground(Color.WHITE);

lbl.setBounds(25, 20, 250, 24);

add(lbl);

txtFile = new JTextField();

txtFile.setBounds(25, 55, 360, 30);

add(txtFile);

btnBrowse = new JButton("📂 Browse");

btnBrowse.setBounds(395, 55, 95, 30);

add(btnBrowse);

btnEncrypt = new JButton("🔒 Encrypt");

btnEncrypt.setBounds(150, 120, 110, 36);

add(btnEncrypt);

btnClose = new JButton("Close");

btnClose.setBounds(270, 120, 110, 36);

add(btnClose);

btnBrowse.addActionListener(e -> {

JFileChooser chooser = new JFileChooser();

if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

txtFile.setText(chooser.getSelectedFile().getAbsolutePath());

}

});

btnEncrypt.addActionListener(e -> {

try {

String in = txtFile.getText().trim();

if (in.isEmpty()) { JOptionPane.showMessageDialog(this, "Please select a file."); return; }

File src = new File(in);

File dst = new File(in + ".enc2");

KeyPair kp = RSAEncryptUtil.loadOrCreateKeyPair();

RSAEncryptUtil.encryptFile(src.getAbsolutePath(), dst.getAbsolutePath(), kp.getPublic());

JOptionPane.showMessageDialog(this, "Encrypted:\n" + dst.getAbsolutePath());

} catch (Exception ex) {

ex.printStackTrace();

JOptionPane.showMessageDialog(this, "Encryption failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);

}

});

btnClose.addActionListener(e -> dispose());

}

} 