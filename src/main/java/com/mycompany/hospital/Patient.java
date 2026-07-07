
package com.mycompany.hospital;
import java.io.Serializable;
import java.util.ArrayList;


public class Patient implements Serializable {

    private static int ID = 1;
    private String name;
    private String phoneNumber;
    private String address;
    private String dateOfBirth;
    private int sex;
    private String doctor;
    private String medicalCondition;
    public static ArrayList<Prescription> prescriptionList;
    private String appointmentDate;

    public Patient(String name, String phoneNumber, String address, String dateOfBirth, int sex, String doctor, String medicalCondition, String appointmentDate) {
        this.ID = ID++;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.sex = sex;
        this.doctor = doctor;
        this.medicalCondition = medicalCondition;
        this.prescriptionList = new ArrayList<>();
        this.appointmentDate = appointmentDate;
    }

    public static int getID() {
        return ID;
    }

    public static void setID(int ID) {
        Patient.ID = ID;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {

        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public int getSex() {
        if (sex == 0) {
            System.out.println("female");
        } else if (sex == 1) {
            System.out.println("male");
        }
        return sex;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }

    public void setPrescriptionList(ArrayList<Prescription> prescriptionList) {
        this.prescriptionList = prescriptionList;
    }

    public String getDoctor() {
        return doctor;
    }

    public String getMedicalCondition() {
        return medicalCondition;
    }

    public ArrayList<Prescription> getPrescriptionList() {
        return prescriptionList;
    }

    public void addPrescription(Prescription prescription) {
        prescriptionList.add(prescription);
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    @Override
    public String toString() {
        return "Patient{" + "name=" + name + ", phoneNumber=" + phoneNumber
                + ", address=" + address + ", dateOfBirth=" + dateOfBirth
                + ", sex=" + sex + ", doctor=" + doctor + ", medicalCondition="
                + medicalCondition + ", prescriptionList=" + prescriptionList
                + ", appointmentDate=" + appointmentDate + '}';
    }

    

}

