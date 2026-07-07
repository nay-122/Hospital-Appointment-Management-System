
package com.mycompany.hospital;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Welcome extends JFrame implements ActionListener {
    JButton startButton;
    private ArrayList<Patient> patients;
    private ArrayList<Clinic> clinics;
    public static AccountGUI frame2;
     public static PatientGUI frame;
    public static PrescriptionWindow prescriptionWindow;
    public static  Clinic1 f;
   public Welcome(){
        setLayout(new BorderLayout());
        setTitle("Welcome");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titleLabel1 = new JLabel("Welcome to Patient Management System");
 
        titleLabel1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        startButton = new JButton("Start");
        startButton.setBorderPainted(false);
        startButton.setFont(new Font("Arial", Font.CENTER_BASELINE, 15));
        //startButton.setPreferredSize(new Dimension(100, 50));
        startButton.addActionListener(this);

        JPanel welcome1 = new JPanel();
        welcome1.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        welcome1.add(titleLabel1);
  
        JPanel welcome3 = new JPanel();
        welcome3.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        welcome3.add(startButton);

        welcome1.setBorder(new EmptyBorder(20, 20, 3, 20));
       
        welcome3.setBorder(new EmptyBorder(0, 40, 40, 40));

     
        add(welcome1, BorderLayout.CENTER);
        add(welcome3, BorderLayout.SOUTH);

        setVisible(true);
    }
    public static void main(String[] args) {
         f = new Clinic1();
        Welcome w = new Welcome();
        frame2 = new AccountGUI();
        
                frame2.pack();
        frame2.setLocationRelativeTo(null);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setVisible(false);
        
        frame=new PatientGUI();//new
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(false);
        
        prescriptionWindow = new PrescriptionWindow();//new
          prescriptionWindow.pack();
       prescriptionWindow.setLocationRelativeTo(null);
       prescriptionWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      prescriptionWindow.setVisible(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        patients = new ArrayList<>();
       clinics = new ArrayList<>();
        if (e.getSource() == startButton) {
            try ( ObjectInputStream PatientInputStream = new ObjectInputStream(new FileInputStream("patients.dat"));  
                    ObjectInputStream ClinicInputStream = new ObjectInputStream(new FileInputStream("Clinic.dat"))) {
                patients = (ArrayList<Patient>) PatientInputStream.readObject();
                clinics = (ArrayList<Clinic>) ClinicInputStream.readObject();
                System.out.println("Data loaded successfully.");
            } catch (IOException | ClassNotFoundException x) {
            }
            dispose();
           frame2.setVisible(true);
           
        }
    }
    }

