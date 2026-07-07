
/*package com.mycompany.hospital;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

class PrescriptionGUI extends JFrame {
    private static JTextField idfield=new JTextField();
     private static JTextField patientid=new JTextField();
      private static JTextField Date=new JTextField();
      private static JTextField drugname=new JTextField();
      private static JTextField drugtype=new JTextField();
      private static JTextField drugduration=new JTextField();
      private static JTextField drugadvice=new JTextField();
      private static JButton chooseclinicButton=new JButton("Choose Clinic");
      private static JButton save2Button=new JButton("save");
    public PrescriptionGUI(){
     
     setTitle("Prescription Registration");
     setSize(400, 300);
     setLocationRelativeTo(null);
     JPanel p1=new JPanel(new GridLayout(1, 3, 5, 5));
     p1.add(new JLabel("ID:"));
     p1.add(idfield);
     p1.add(new JLabel("Patient ID:"));
     p1.add(patientid);
     p1.add(new JLabel("Date"));
     p1.add(Date);
       
    JPanel p2=new JPanel(new GridLayout(4, 2, 5, 5));
    p2.add(new JLabel("Drug Name:"));
    p2.add(drugname);
    p2.add(new JLabel("Drug Type:"));
    p2.add(drugtype);
    p2.add(new JLabel("Drug Duration:"));
    p2.add(drugduration);
     p2.add(new JLabel("Drug Advice:"));
     p2.add(drugadvice);
     
     JPanel p3=new JPanel(new FlowLayout(FlowLayout.RIGHT));
     p3.add(save2Button);
     p3.add(chooseclinicButton);
    
     JPanel mainp=new JPanel();
     mainp.add(p1,BorderLayout.NORTH);
     mainp.add(p2,BorderLayout.CENTER);
     mainp.add(p3,BorderLayout.SOUTH);
     add(mainp);
     save2Button.addActionListener(new Save2ButtonListener());
     
}

    private static class Save2ButtonListener implements ActionListener {

        public Save2ButtonListener() {
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            
        }
    }
    
    
*/