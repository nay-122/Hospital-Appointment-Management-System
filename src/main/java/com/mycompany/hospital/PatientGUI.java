package com.mycompany.hospital;


import static com.mycompany.hospital.Welcome.frame;
import static com.mycompany.hospital.Welcome.prescriptionWindow;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PatientGUI extends JFrame {

    private static JLabel l = new JLabel("");
    private static JTextField nameField = new JTextField();
    private static JTextField phoneNumberField = new JTextField();
    private static JTextField dateOfBirthField = new JTextField();
    private static JTextField doctorField = new JTextField();
    private static JTextField medicalConditionField = new JTextField();
    private static JTextField appointmentField = new JTextField();

    private static JComboBox<String> addressComboBox = new JComboBox<>(new String[]{"Tripoli", "Sidon", "Beirut", "Zahle", "Baalbek", "Byblos"});
    private static JComboBox<String> sexComboBox = new JComboBox<>(new String[]{"Female", "Male"});

    private static JButton saveButton = new JButton("Save");
    private static JButton continueButton = new JButton("continue");
    public static ArrayList<Patient> patients;
    //private static ArrayList<Patient> patient = new ArrayList<>();
    //private static PrescriptionWindow prescriptionWindow;
    //private  static PatientGUI frame;
    public PatientGUI() {
        setLayout(new BorderLayout());
        JPanel panel1 = new JPanel();

        panel1.add(new JLabel("Doctor Name:"));
        panel1.add(doctorField);
        panel1.setLayout(new GridLayout(1, 2, 5, 5));

        JPanel panel2 = new JPanel();
        panel2.add(new JLabel("Patient Name:"));
        panel2.add(nameField);
        panel2.add(new JLabel(" PHone Number:"));
        panel2.add(phoneNumberField);
        panel2.add(new JLabel("Address:"));
        panel2.add(addressComboBox);
        panel2.add(new JLabel("Sex:"));
        panel2.add(sexComboBox);
        panel2.setLayout(new GridLayout(2, 4, 5, 5));

        JPanel panel3 = new JPanel();
        panel3.add(new JLabel("Date of Birth(YYYY-MM-DD):"));
        panel3.add(dateOfBirthField);
        panel3.add(new JLabel("Medical Condition"));
        panel3.add(medicalConditionField);
        panel3.add(new JLabel("Appointment (YYYY-MM-DDTHH:MM):"));
        panel3.add(appointmentField);
        panel3.setLayout(new GridLayout(3, 2, 5, 5));

        JPanel panel4 = new JPanel();
        panel4.add(saveButton);
        panel4.add(continueButton);
        panel4.add(l);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panel1, BorderLayout.NORTH);
        mainPanel.add(panel2, BorderLayout.CENTER);
        mainPanel.add(panel3, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        add(panel4, BorderLayout.SOUTH);

        setTitle("Register Patient ");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        saveButton.addActionListener(new SaveButtonListener());
       continueButton.addActionListener(new ContinueButtonListener());
    }

    public static void main(String[] args) {
        /*   frame=new PatientGUI();
       frame.pack();
       frame.setLocationRelativeTo(null);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setVisible(true);
       prescriptionWindow.pack();
       prescriptionWindow.setLocationRelativeTo(null);
       prescriptionWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      prescriptionWindow.setVisible(false);*/
    }

    private static class SaveButtonListener implements ActionListener {

       

        public SaveButtonListener() {

        }

        @Override
        public void actionPerformed(ActionEvent e) {

            String name = nameField.getText();
            String phoneNumber = phoneNumberField.getText();
            String dateOfBirthText = dateOfBirthField.getText();
            String doctorName = doctorField.getText();
            String medicalCondition = medicalConditionField.getText();
            String appointment = appointmentField.getText();
            String address = (String) addressComboBox.getSelectedItem();
            String sexText = (String) sexComboBox.getSelectedItem();
            int sex = "Female".equals(sexText) ? 0 : 1;

            String dateString = dateOfBirthField.getText();
            Patient patient = new Patient(name, phoneNumber, address, dateOfBirthText, sex, doctorName, medicalCondition, dateString);

            patients = new ArrayList<>();
            patients.add(patient);

            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            try {
                Date date = formatter.parse(dateString);

            } catch (ParseException ex) {
                l.setText("Invalid date format ");
            }
            try {
                ObjectOutputStream out = new ObjectOutputStream(
                        new FileOutputStream("patients.dat"));
                out.writeObject(patients);
                l.setText("Patient information saved successfully! ");
                out.flush();
                out.close();

            } catch (Exception ex) {
                ex.getMessage();
            }

        }

    }

   public static class ContinueButtonListener implements ActionListener {

       ContinueButtonListener() {
       }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == continueButton) {
                if (!((nameField == null) || (phoneNumberField == null) || (dateOfBirthField == null) || (doctorField == null) || (medicalConditionField == null) || (appointmentField == null))) {
                    //   prescriptionWindow = new PrescriptionWindow();
                   frame.setVisible(true);
                   l.setText("please enter the whole info!");
                    // prescriptionWindow = new PrescriptionWindow();
                   frame.setVisible(false);
                    prescriptionWindow.setVisible(true);
               }
            }
       }

 }

                }
