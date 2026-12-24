import java.awt.*;
import java.io.File;
import java.security.KeyPair;
import javax.swing.*;
public class frmDec extends JFrame {
private JTextField txtFile;
private JButton btnBrowse, btnDecrypt, btnClose;
public frmDec() {
setTitle("Decrypt File (ENC2)");
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setSize(520, 230);
setLocationRelativeTo(null);
setContentPane(new frmMain.GradientPanel(new Color(160, 80, 60), new Color(40, 20,
20)));
setLayout(null);
JLabel lbl = new JLabel("Select .enc2 file to decrypt:");
lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
lbl.setForeground(Color.WHITE);
lbl.setBounds(25, 20, 300, 24);
add(lbl);
txtFile = new JTextField();
txtFile.setBounds(25, 55, 360, 30);
add(txtFile);
btnBrowse = new JButton(" Browse");
btnBrowse.setBounds(395, 55, 95, 30);
add(btnBrowse);
btnDecrypt = new JButton(" Decrypt");
btnDecrypt.setBounds(150, 120, 110, 36);
add(btnDecrypt);
btnClose = new JButton("Close");
btnClose.setBounds(270, 120, 110, 36);
add(btnClose);
// Browse button action
btnBrowse.addActionListener(e -> {
JFileChooser chooser = new JFileChooser();
if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
txtFile.setText(chooser.getSelectedFile().getAbsolutePath());
}
});
// Decrypt button action
btnDecrypt.addActionListener(e -> {
try {
String in = txtFile.getText().trim();
if (in.isEmpty()) {
JOptionPane.showMessageDialog(this, "Please select a file.");
return;
}
if (!in.endsWith(".enc2")) {
JOptionPane.showMessageDialog(this, "Please select a .enc2 file.");
return;
}
KeyPair kp = RSAEncryptUtil.loadOrCreateKeyPair();
String out = suggestDecryptedName(in); // restores original filename/extension
RSAEncryptUtil.decryptFile(in, out, kp.getPrivate());
JOptionPane.showMessageDialog(this, "File decrypted:\n" + out);
} catch (Exception ex) {
ex.printStackTrace();
JOptionPane.showMessageDialog(this, "Decryption failed: " + ex.getMessage(),
"Error", JOptionPane.ERROR_MESSAGE);
}
});
// Close button action
btnClose.addActionListener(e -> dispose());
}
/**
* Suggest an output filename by stripping ".enc2".
* If the original file already exists, generate " (dec 1)", " (dec 2)", etc.
*/
private static String suggestDecryptedName(String enc2Path) {
// Remove ".enc2"
String base = enc2Path.substring(0, enc2Path.length() - 5);
File candidate = new File(base);
if (!candidate.exists()) return base;
// If base exists, create alternates like "file (dec 1).ext"
int dot = base.lastIndexOf('.');
String name = (dot > 0) ? base.substring(0, dot) : base;
String ext = (dot > 0) ? base.substring(dot) : "";
for (int i = 1; i < 1000; i++) {
File alt = new File(name + " (dec " + i + ")" + ext);
if (!alt.exists()) return alt.getAbsolutePath();
}
// Fallback
return base + ".dec";
}
}