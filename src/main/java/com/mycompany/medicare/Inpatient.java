/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicare;

/**
 *
 * @author hleng
 */
class Inpatient extends Patient{
private int wardNumber;
    private String bedNumber;
    
    // Constructor with super() to initialize parent class
    public Inpatient(String patientId, String firstName, String lastName, int age, 
                     String gender, String medicalCondition, 
                     int wardNumber, String bedNumber) {
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    
    // Getter and setter for ward number
    public int getWardNumber() {
        return wardNumber;
    }
    
    public void setWardNumber(int wardNumber) {
        this.wardNumber = wardNumber;
    }
    
    // Getter and setter for bed number
    public String getBedNumber() {
        return bedNumber;
    }
    
    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }
    
    // Override method to include ward and bed details
    @Override
    public String displayDetails() {
        return super.displayDetails() + 
               "\nWard Number: " + wardNumber + 
               "\nBed Number: " + bedNumber;
    }    
}
