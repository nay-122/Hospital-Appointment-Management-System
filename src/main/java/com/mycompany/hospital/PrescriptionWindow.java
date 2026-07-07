
package com.mycompany.hospital;

import static com.mycompany.hospital.Patient.prescriptionList;
import static com.mycompany.hospital.Welcome.f;
import static com.mycompany.hospital.Welcome.prescriptionWindow;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

class PrescriptionWindow extends JFrame {
 public ArrayList<Patient> patients;

    private static JTextField idfield=new JTextField();
     private static JTextField patientid=new JTextField();
      private static JTextField Date=new JTextField();
      private static JTextField drugname=new JTextField();
      private static JTextField drugtype=new JTextField();
      private static JTextField drugduration=new JTextField();
      private static JTextField drugadvice=new JTextField();
      private static JButton HistoryButton=new JButton("History");
      private static JButton saveButton=new JButton("save");
    public PrescriptionWindow(){
     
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
     p3.add(saveButton);
     p3.add(HistoryButton);
    saveButton.addActionListener(new saveListener());
     JPanel mainp=new JPanel();
     mainp.add(p1,BorderLayout.NORTH);
     mainp.add(p2,BorderLayout.CENTER);
     mainp.add(p3,BorderLayout.SOUTH);
     add(mainp);
     HistoryButton.addActionListener(new HisButtonListener());
}

    private static class saveListener implements ActionListener {

        public saveListener() {
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            //ArrayList<Prescription> p1 ;
             String idp = idfield.getText();
                String idpa = patientid.getText();
                String date = Date.getText();
                String dName = drugname.getText();
                String dtype = drugtype.getText();
                String durat = drugduration.getText();
                String advice =drugadvice.getText();
             
         Prescription p = new Prescription(Integer.parseInt(idp), Integer.parseInt(idpa),date, dName,dtype, durat, advice);
        // p1 = new ArrayList<Prescription>();
        prescriptionList.add(p);
        
          ObjectOutputStream out1 = null;
            try {
                out1 = new ObjectOutputStream(
                        new FileOutputStream("prescription.dat"));
                saveButton.setText("Saved");
            } catch (IOException ex) {
                Logger.getLogger(PrescriptionWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
            try {
                out1.writeObject(p);
            } catch (IOException ex) {
                Logger.getLogger(PrescriptionWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
                
            try {
                out1.flush();
            } catch (IOException ex) {
                Logger.getLogger(PrescriptionWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
            try {
                out1.close();
            } catch (IOException ex) {
                Logger.getLogger(PrescriptionWindow.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
    }
    public void getPatientHistory(Patient p) throws Exception {
    if (!patients.contains(p)) {
        throw new Exception("Patient does not exist!");
    } else {
        System.out.println("Patient History for " + p.getName());
        ArrayList<Prescription> prescriptions = p.getPrescriptionList();
        for (int i = 0; i < prescriptions.size(); i++) {
            
            Prescription prescription = prescriptions.get(i);
            System.out.println("Drug Name: " +prescription.getDrugName() + "Drug Duration: " + prescription.getDrugDuration());
        }
        }
    
 
}
    public static void main(String[] args) {
           // PrescriptionWindow p=new PrescriptionWindow ();
            prescriptionWindow.setVisible((true));
        }

    private static class HisButtonListener implements ActionListener{

        public HisButtonListener() {
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource()=="HistoryButton")
                prescriptionWindow.setVisible((false));
            
           
            
        }
    }
}
    