
package com.mycompany.hospital;
public class Prescription {
        private int ID;
    private int patientID;
    private String date;
    private String drugName;
    private String drugType;
    private String drugDuration;
    private String drugAdvice;

    public int getID() {
        return ID;
    }

    public int getPatientID() {
        return patientID;
    }

    public String getDate() {
        return date;
    }

    public String getDrugName() {
        return drugName;
    }

    public String getDrugType() {
        return drugType;
    }

    public String getDrugDuration() {
        return drugDuration;
    }

    public String getDrugAdvice() {
        return drugAdvice;
    }

    public Prescription(int ID, int patientID, String date, String drugName, String drugType, String drugDuration, String drugAdvice) {
        this.ID = ID;
        this.patientID = patientID;
        this.date = date;
        this.drugName = drugName;
        this.drugType = drugType;
        this.drugDuration = drugDuration;
        this.drugAdvice = drugAdvice;
    }
    

    public String showPrescription(int ID) {
        if (this.ID == ID) {
       return "Prescription{" + "ID=" + ID + ", patientID=" + patientID + ", date=" + date + ", drugName=" + drugName + ", drugType=" + drugType + ", drugDuration=" + drugDuration + ", drugAdvice=" + drugAdvice + '}';
        } else {
            return"Prescription not found with ID: " + ID;
        }
    }
}
