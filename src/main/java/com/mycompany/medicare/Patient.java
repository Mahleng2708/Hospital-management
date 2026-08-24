/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicare;

/**
 *
 * @author hleng
 */
class Patient {
 // Patient personal information fields
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;
    
    // Constructor to create a new patient record
    public Patient(String patientId, String firstName, String lastName, int age, 
        String gender, String medicalCondition, PatientCategory category) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }
    
    // Accessor methods for patient ID
    public String getPatientId() {
        return patientId;
    }
    
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    
    // Accessor methods for first name
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    // Accessor methods for last name
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    // Accessor methods for age
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Accessor methods for gender
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    // Accessor methods for medical condition
    public String getMedicalCondition() {
        return medicalCondition;
    }
    
    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition = medicalCondition;
    }
    
    // Accessor methods for patient category
    public PatientCategory getCategory() {
        return category;
    }
    
    public void setCategory(PatientCategory category) {
        this.category = category;
    }
    
    // Method to display all patient information
    public String displayDetails() {
        return "Patient ID: " + patientId + 
               "\nName: " + firstName + " " + lastName + 
               "\nAge: " + age + 
               "\nGender: " + gender + 
               "\nMedical Condition: " + medicalCondition + 
               "\nCategory: " + category;
    }
    
    // Method to return full name of patient
    public String getFullName() {
        return firstName + " " + lastName;
    }   
}
