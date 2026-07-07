package com.mycompany.hospital;

import static com.mycompany.hospital.Welcome.f;
import static com.mycompany.hospital.Welcome.frame;
import static com.mycompany.hospital.Welcome.frame2;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AccountGUI extends JFrame {
    //public static AccountGUI frame2;
  //  public static PatientGUI frame;
   // public static PrescriptionWindow prescriptionWindow;
    //PrescriptionWindow pre;//new
    private static JTextField username = new JTextField(20);
    private static JTextField password = new JTextField(20);
    private static JButton loginButton = new JButton("Login");

    public AccountGUI() {
        setSize(400,300);
        JPanel panel1 = new JPanel(new GridLayout(3, 2, 5, 5));
        panel1.add(new JLabel("username:"), BorderLayout.CENTER);
        panel1.add(username, BorderLayout.CENTER);
        panel1.add(new JLabel("password"), BorderLayout.CENTER);
        panel1.add(password, BorderLayout.CENTER);
        panel1.add(loginButton, BorderLayout.NORTH);
        add(panel1);
        loginButton.addActionListener(new ButtonListener());
    }

    public static void main(String[] args) {
       /*frame2 = new AccountGUI();
        frame2.pack();
        frame2.setLocationRelativeTo(null);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setVisible(true);
        
        frame=new PatientGUI();//new
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(false);
        
        prescriptionWindow = new PrescriptionWindow();//new
          prescriptionWindow.pack();
       prescriptionWindow.setLocationRelativeTo(null);
       prescriptionWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      prescriptionWindow.setVisible(false);*/
    }

    private static class ButtonListener implements ActionListener {

        public ButtonListener() {
        }

        @Override
        public void actionPerformed(ActionEvent e) {
           
                if (username.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Please fill out username");
        } else if (password.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Please fill out password");
        } else if ((username.getText().contains("Fatima Ayoub") && password.getText().contains("123"))||(username.getText().contains("Zainab Noureldeen") && password.getText().contains("456"))) {
           if (e.getSource() == loginButton){
              //frame = new PatientGUI();
              frame2.setVisible(false);
              f.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Wrong username or password!", "Message", JOptionPane.ERROR_MESSAGE);

        }
                
        }}}}
    




