
package com.mycompany.hospital;

import static com.mycompany.hospital.Welcome.f;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

class Clinic1 extends JFrame {
    
    JLabel cname = new JLabel("Clinic Name:");
    JTextField txtcname = new JTextField(8);
    JLabel found = new JLabel();
    
    JButton save = new JButton("Save");
    JButton remove = new JButton("Remove");
    JButton patient = new JButton("Patient");
    
    public ArrayList<ClinicField> clinic = new ArrayList();
    
    public Clinic1() {
        loadClinicList();
        
        JLabel title = new JLabel("Patient Management System");
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        JPanel p2 = new JPanel(new GridLayout(1, 2, 20, 20));
        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        setTitle("Clinic Choice");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        p1.add(title);
        
        p2.add(cname);
        p2.add(txtcname);
        
        p3.add(save);
        p3.add(remove);
        p3.add(patient);
        p3.add(found);
        
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.SOUTH);
        
        ActionListener saveListen = new Save();
        save.addActionListener(saveListen);
        ActionListener removeListen = new Remove();
        remove.addActionListener(removeListen);
        ActionListener moveListen = new movePatient();
        patient.addActionListener(moveListen);
    }

    private void loadClinicList() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("Clinic.dat"))) {
            clinic = (ArrayList<ClinicField>) in.readObject();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Clinic1.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException | ClassNotFoundException ex) {
            Logger.getLogger(Clinic1.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void openClinicWindow() {
        Clinic1 clinic = new Clinic1();
        clinic.setVisible(rootPaneCheckingEnabled);
        this.dispose();
    }
    
    public void openPatientWindow() {
        PatientGUI patient = new PatientGUI();
        patient.setVisible(rootPaneCheckingEnabled);
        this.dispose();
        
    }
    
    public void openPrescriptionWindow() {
        PrescriptionWindow prescription = new PrescriptionWindow();
        prescription.setVisible(rootPaneCheckingEnabled);
        this.dispose();
    }
    
    private class Save implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {
            clinic.add(new ClinicField(txtcname.getText()));
            try {
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Clinic.dat"));
                out.writeObject(clinic);
                remove.setText("Remove");
                save.setText("Saved");                
                out.close();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    private class Remove implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {
            
            try {
                ObjectInputStream in = new ObjectInputStream(new FileInputStream("Clinic.dat"));
                clinic = (ArrayList<ClinicField>) in.readObject();
                boolean find = false;
                for (int i = 0; i < clinic.size(); i++) {
                    if (clinic.get(i).getClinicname().equals(txtcname.getText())) {
                        find = true;
                        clinic.remove(i);
                        break;
                    }
                }
                
                if (find) {
                    remove.setText("Removed");
                    save.setText("Save");
                    found.setText("");
                } else {
                    remove.setText("Remove");
                    save.setText("Save");
                    found.setText("Doesn't exist");
                }
                
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Clinic.dat"));
                out.writeObject(clinic);
                out.close();
                in.close();
            } catch (FileNotFoundException ex) {
                Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    private class movePatient implements ActionListener {
        
        @Override
        public void actionPerformed(ActionEvent e) {
            openPatientWindow();
        }
        
    }
    
    public static void main(String[] args) {
       // Clinic1 f = new Clinic1();
        f.setVisible(true);
    }
}

class ClinicField implements Serializable {
    
    private String clinicname;
    
    public ClinicField(String clinicname) {
        this.clinicname = clinicname;
    }
    
    public boolean equalClinicName(ClinicField name) {
        return (this.clinicname.equals(name.clinicname));
    }
    
    public String getClinicname() {
        return clinicname;
    }
    
    public void setClinicname(String clinicname) {
        this.clinicname = clinicname;
    }
    
   
}

