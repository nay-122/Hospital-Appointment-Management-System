package com.mycompany.hospital;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Clinic {
    private String name;
    private int maxPatients;
   public ArrayList<Patient> patients;

    public Clinic(String name, int maxPatients) {
        this.name = name;
        this.maxPatients = maxPatients;
        this.patients = new ArrayList<>();
    }

    public void addPatient(Patient p) throws Exception {
        if (patients.size() >= maxPatients) {
            throw new Exception("Clinic is at maximum capacity!");
        } else if (patients.contains(p)) {
            throw new Exception("Patient already exists!");
        } else {
            patients.add(p);
        }
    }

    public void removePatient(Patient p) throws Exception {
        if (!patients.contains(p)) {
            throw new Exception("Patient does not exist!");
        } else {
            patients.remove(p);
        }
    }

    public void movePatient(Patient p, Clinic c) {
        try {
            this.removePatient(p);
        } catch (Exception ex) {
            Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            c.addPatient(p);
        } catch (Exception ex) {
            Logger.getLogger(Clinic.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ArrayList<Patient> getListOfPatients() {
        return patients;
    }

public ArrayList<Patient> getListOfPatientsByMedicalCondition(String s) {
    ArrayList<Patient> result = new ArrayList<>();
    for (int i = 0; i < patients.size(); i++) {
        Patient p = patients.get(i);
        if (p.getMedicalCondition().equals(s)) {
            result.add(p);
        }
    }
    return result;
}



}


