import java.awt.AWTEvent;

import java.awt.BorderLayout;

import java.awt.Button;

import java.awt.Dialog;

import java.awt.Dimension;

import java.awt.Font;

import java.awt.Frame;

import java.awt.Label;

import java.awt.Rectangle;

import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;

import java.awt.event.WindowEvent;

import javax.swing.JLabel;

public class MsgBox extends Dialog {

private Label label1 = new Label();

private Button button1 = new Button();

private Button button2 = new Button();

String msg = "";

int type = 0;

public MsgBox(Dialog parent, String title, String msg) {

super(parent, title, true);

this.msg = msg;

enableEvents(AWTEvent.WINDOW_EVENT_MASK);

try {

jbInit();

} catch (Exception e) {

e.printStackTrace();

}

}

protected void processWindowEvent(WindowEvent e) {

if (e.getID() == WindowEvent.WINDOW_CLOSING) {

cancel();

}

super.processWindowEvent(e);

}

void cancel() {}

private void jbInit() throws Exception {

this.setSize(new Dimension(444, 120));

this.setLayout(null);

label1.setText(msg);

label1.setBounds(new Rectangle(10, 20, 400, 25));

label1.setFont(new Font("Tahoma", 1, 14));

label1.setAlignment(1);

button1.setLabel("YES");

button1.setBounds(new Rectangle(110, 50, 80, 30));

button1.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

button1_actionPerformed(e);

}

});

button2.setLabel("NO");

button2.setBounds(new Rectangle(200, 50, 90, 30));

button2.addActionListener(new ActionListener() {

public void actionPerformed(ActionEvent e) {

button2_actionPerformed(e);

}

});

this.add(label1, null);

this.add(button2, null);

this.add(button1, null);

}

private void button2_actionPerformed(ActionEvent e) {

type = 0;

setVisible(false);

}

private void button1_actionPerformed(ActionEvent e) {

type = 1;

setVisible(false);

}

}
