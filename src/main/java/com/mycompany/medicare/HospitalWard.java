/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicare;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author hleng
 */
class HospitalWard {
 // Patient and bed management collections
    private ArrayList<Patient> patientList;
    private String[][] wardBeds;
    private String[] bedIdList;
    private Scanner inputReader;
    private int wardId;
    
    // Constructor initializes the ward system
    public HospitalWard() {
        this.patientList = new ArrayList<>();
        this.wardBeds = new String[4][5];
        this.bedIdList = new String[20];
        this.inputReader = new Scanner(System.in);
        this.wardId = 1;
        setupWardBeds();
    }
    
    // Creates bed numbers from B01 to B20 in grid format
    private void setupWardBeds() {
        int bedCounter = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                bedCounter++;
                String bedLabel = String.format("B%02d", bedCounter);
                wardBeds[row][col] = bedLabel;
                bedIdList[bedCounter - 1] = bedLabel;
            }
        }
    }
    
    // Shows the main menu options
    public void showMenu() {
        System.out.println("\n------------------------------------------------");
        System.out.println(" MEDICARE HOSPITAL - PATIENT ADMISSION");
        System.out.println("------------------------------------------------");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");
        System.out.println("11. Generate Ward Report");
        System.out.println("12. Exit");
        System.out.print("\nEnter your choice: ");
    }
    
    // Registers a new patient into the system
    public void registerNewPatient() {
        System.out.println("--- REGISTER PATIENT ---");
        
        String patientId = getValidPatientId();
        
        System.out.print("Enter First Name: ");
        String fName = inputReader.nextLine();
        while (fName.trim().isEmpty()) {
            System.out.print("First Name cannot be empty! Enter First Name: ");
            fName = inputReader.nextLine();
        }
        
        System.out.print("Enter Last Name: ");
        String lName = inputReader.nextLine();
        while (lName.trim().isEmpty()) {
            System.out.print("Last Name cannot be empty! Enter Last Name: ");
            lName = inputReader.nextLine();
        }
        
        int patientAge = getValidAge();
        
        String patientGender = getValidGender();
        
        System.out.print("Enter Medical Condition: ");
        String healthCondition = inputReader.nextLine();
        while (healthCondition.trim().isEmpty()) {
            System.out.print("Medical Condition cannot be empty! Enter Medical Condition: ");
            healthCondition = inputReader.nextLine();
        }
        
        System.out.println("\nSelect Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Choice: ");
        int categoryOption = getValidCategoryChoice();
        
        Patient newPatient;
        if (categoryOption == 1) {
            System.out.print("Enter Ward Number: ");
            int wardNum = Integer.parseInt(inputReader.nextLine());
            String bedNum = getValidBedNumber();
            newPatient = new Inpatient(patientId, fName, lName, patientAge, patientGender, healthCondition, wardNum, bedNum);
        } else if (categoryOption == 2) {
            newPatient = new Patient(patientId, fName, lName, patientAge, patientGender, healthCondition, PatientCategory.OUTPATIENT);
        } else {
            newPatient = new Patient(patientId, fName, lName, patientAge, patientGender, healthCondition, PatientCategory.EMERGENCY);
        }
        
        patientList.add(newPatient);
        System.out.println("Patient registered successfully!");
        pauseForUser();
    }
    
    // Validates and returns a unique patient ID
    private String getValidPatientId() {
        String id;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Patient ID (must start with P and numbers e.g., P001): ");
            id = inputReader.nextLine();
            
            if (id.trim().isEmpty()) {
                System.out.println("ID cannot be empty!");
                continue;
            }
            
            if (!id.matches("P[0-9]+")) {
                System.out.println("Invalid format! ID must start with 'P' followed by numbers (e.g., P001)");
                continue;
            }
            
            boolean idExists = false;
            for (Patient p : patientList) {
                if (p.getPatientId().equals(id)) {
                    idExists = true;
                    break;
                }
            }
            
            if (idExists) {
                System.out.println("Patient ID already exists!");
            } else {
                isValid = true;
            }
        } while (!isValid);
        
        return id;
    }
    
    // Validates and returns a valid age between 0-120
    private int getValidAge() {
        int age = 0;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Age (must be between 0 and 120): ");
            String ageInput = inputReader.nextLine();
            
            try {
                age = Integer.parseInt(ageInput);
                if (age >= 0 && age <= 120) {
                    isValid = true;
                } else {
                    System.out.println("Invalid age! Age must be between 0 and 120.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        } while (!isValid);
        
        return age;
    }
    
    // Validates and returns a valid gender
    private String getValidGender() {
        String gender;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Gender (Male/Female/Other): ");
            gender = inputReader.nextLine();
            
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("Other")) {
                isValid = true;
            } else {
                System.out.println("Invalid gender! Please enter: Male, Female, or Other");
            }
        } while (!isValid);
        
        return gender;
    }
    
    // Validates category selection (1-3)
    private int getValidCategoryChoice() {
        int choice = 0;
        boolean isValid = false;
        
        do {
            String userInput = inputReader.nextLine();
            try {
                choice = Integer.parseInt(userInput);
                if (choice >= 1 && choice <= 3) {
                    isValid = true;
                } else {
                    System.out.print("Invalid choice! Enter 1, 2, or 3: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number (1, 2, or 3): ");
            }
        } while (!isValid);
        
        return choice;
    }
    
    // Validates bed number format and availability
    private String getValidBedNumber() {
        String bedNumber;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Bed Number (B01 to B20): ");
            bedNumber = inputReader.nextLine().toUpperCase();
            
            if (bedNumber.matches("B([0-1][0-9]|20)")) {
                boolean isTaken = checkBedOccupied(bedNumber);
                if (!isTaken) {
                    isValid = true;
                } else {
                    System.out.println("Bed " + bedNumber + " is already occupied! Choose another.");
                }
            } else {
                System.out.println("Invalid bed number! Must be B01 to B20 (e.g., B01, B05, B20)");
            }
        } while (!isValid);
        
        return bedNumber;
    }
    
    // Checks if a specific bed is occupied
    private boolean checkBedOccupied(String bedNumber) {
        for (Patient p : patientList) {
            if (p instanceof Inpatient) {
                String bed = ((Inpatient) p).getBedNumber();
                if (bed != null && bed.equals(bedNumber)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    // Validates search ID input
    private String getValidSearchId() {
        String id;
        boolean isValid = false;
        
        do {
            System.out.print("Enter Patient ID: ");
            id = inputReader.nextLine();
            
            if (id.trim().isEmpty()) {
                System.out.println("ID cannot be empty!");
            } else {
                isValid = true;
            }
        } while (!isValid);
        
        return id;
    }
    
    // Searches and displays patient information
    public void searchForPatient() {
        System.out.println("\n--- SEARCH PATIENT ---");
        String searchId = getValidSearchId();
        
        for (Patient p : patientList) {
            if (p.getPatientId().equals(searchId)) {
                System.out.println("\n------------------------------------------------");
                System.out.println(p.displayDetails());
                System.out.println("------------------------------------------------");
                pauseForUser();
                return;
            }
        }
        
        System.out.println("Patient not found!");
        pauseForUser();
    }
    
    // Updates patient information
    public void modifyPatient() {
        System.out.println("\n--- UPDATE PATIENT ---");
        String updateId = getValidSearchId();
        
        for (Patient p : patientList) {
            if (p.getPatientId().equals(updateId)) {
                System.out.print("Enter New First Name (" + p.getFirstName() + "): ");
                String newFirstName = inputReader.nextLine();
                if (!newFirstName.trim().isEmpty()) p.setFirstName(newFirstName);
                
                System.out.print("Enter New Last Name (" + p.getLastName() + "): ");
                String newLastName = inputReader.nextLine();
                if (!newLastName.trim().isEmpty()) p.setLastName(newLastName);
                
                System.out.print("Enter New Age (" + p.getAge() + "): ");
                String ageInput = inputReader.nextLine();
                if (!ageInput.trim().isEmpty()) {
                    try {
                        int newAge = Integer.parseInt(ageInput);
                        if (newAge >= 0 && newAge <= 120) {
                            p.setAge(newAge);
                        } else {
                            System.out.println("Invalid age! Keeping old value.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Keeping old value.");
                    }
                }
                
                System.out.print("Enter New Gender (" + p.getGender() + "): ");
                String newGender = inputReader.nextLine();
                if (!newGender.trim().isEmpty()) {
                    if (newGender.equalsIgnoreCase("Male") || newGender.equalsIgnoreCase("Female") || newGender.equalsIgnoreCase("Other")) {
                        p.setGender(newGender);
                    } else {
                        System.out.println("Invalid gender! Keeping old value.");
                    }
                }
                
                System.out.print("Enter New Medical Condition (" + p.getMedicalCondition() + "): ");
                String newCondition = inputReader.nextLine();
                if (!newCondition.trim().isEmpty()) p.setMedicalCondition(newCondition);
                
                System.out.println("Patient updated successfully!");
                pauseForUser();
                return;
            }
        }
        
        System.out.println("Patient not found!");
        pauseForUser();
    }
    
    // Removes a patient from the system
    public void removePatient() {
        System.out.println("\n--- DELETE PATIENT ---");
        String deleteId = getValidSearchId();
        
        for (int position = 0; position < patientList.size(); position++) {
            if (patientList.get(position).getPatientId().equals(deleteId)) {
                patientList.remove(position);
                System.out.println("Patient deleted successfully!");
                pauseForUser();
                return;
            }
        }
        
        System.out.println("Patient not found!");
        pauseForUser();
    }
    
    // Displays all registered patients
    public void showAllPatients() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     ALL REGISTERED PATIENTS");
        System.out.println("------------------------------------------------");
        
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.");
            pauseForUser();
            return;
        }
        
        int patientNumber = 1;
        for (Patient p : patientList) {
            System.out.println("\nPatient " + patientNumber + ":");
            System.out.println("------------------------------------------------");
            System.out.println(p.displayDetails());
            patientNumber++;
        }
        pauseForUser();
    }
    
    // Allocates a bed to an inpatient
    public void assignBed() {
        System.out.println("\n--- ALLOCATE BED ---");
        String patientId = getValidSearchId();
        
        Patient foundPatient = null;
        for (Patient p : patientList) {
            if (p.getPatientId().equals(patientId)) {
                foundPatient = p;
                break;
            }
        }
        
        if (foundPatient == null) {
            System.out.println("Patient not found!");
            pauseForUser();
            return;
        }
        
        if (!(foundPatient instanceof Inpatient)) {
            System.out.println("Only Inpatients can be allocated a bed!");
            pauseForUser();
            return;
        }
        
        String freeBed = findFreeBed();
        if (freeBed == null) {
            System.out.println("No beds available!");
            pauseForUser();
            return;
        }
        
        ((Inpatient) foundPatient).setBedNumber(freeBed);
        ((Inpatient) foundPatient).setWardNumber(wardId);
        System.out.println("Bed " + freeBed + " allocated to " + foundPatient.getFullName());
        pauseForUser();
    }
    
    // Finds and returns an available bed
    public String findFreeBed() {
        boolean[] bedStatus = getBedOccupancy();
        for (int position = 0; position < bedIdList.length; position++) {
            if (!bedStatus[position]) {
                return bedIdList[position];
            }
        }
        return null;
    }
    
    // Returns array of bed occupancy status
    public boolean[] getBedOccupancy() {
        boolean[] occupied = new boolean[20];
        for (Patient p : patientList) {
            if (p instanceof Inpatient) {
                String bedNumber = ((Inpatient) p).getBedNumber();
                if (bedNumber != null && !bedNumber.isEmpty()) {
                    for (int position = 0; position < bedIdList.length; position++) {
                        if (bedIdList[position].equals(bedNumber)) {
                            occupied[position] = true;
                            break;
                        }
                    }
                }
            }
        }
        return occupied;
    }
    
    // Releases a bed from an inpatient
    public void freeBed() {
        System.out.println("\n--- RELEASE BED ---");
        String patientId = getValidSearchId();
        
        for (Patient p : patientList) {
            if (p.getPatientId().equals(patientId) && p instanceof Inpatient) {
                ((Inpatient) p).setBedNumber(null);
                ((Inpatient) p).setWardNumber(0);
                System.out.println("Bed released for " + p.getFullName());
                pauseForUser();
                return;
            }
        }
        
        System.out.println("Inpatient not found!");
        pauseForUser();
    }
    
    // Shows the complete ward layout with bed status
    public void showWardMap() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     WARD LAYOUT - Ward " + wardId);
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = getBedOccupancy();
        int position = 0;
        
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                String bedName = wardBeds[row][col];
                boolean isTaken = bedStatus[position];
                String bedState = isTaken ? "[OCCUPIED]" : "[AVAILABLE]";
                System.out.printf("%-12s %-12s", bedName, bedState);
                position++;
            }
            System.out.println();
        }
        pauseForUser();
    }
    
    // Lists all available beds
    public void showFreeBeds() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     AVAILABLE BEDS");
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = getBedOccupancy();
        int freeCount = 0;
        
        for (int position = 0; position < bedIdList.length; position++) {
            if (!bedStatus[position]) {
                System.out.println(bedIdList[position] + " - AVAILABLE");
                freeCount++;
            }
        }
        
        System.out.println("\nTotal Available Beds: " + freeCount);
        pauseForUser();
    }
    
    // Lists all occupied beds
    public void showTakenBeds() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     OCCUPIED BEDS");
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = getBedOccupancy();
        int takenCount = 0;
        
        for (int position = 0; position < bedIdList.length; position++) {
            if (bedStatus[position]) {
                System.out.println(bedIdList[position] + " - OCCUPIED");
                takenCount++;
            }
        }
        
        System.out.println("\nTotal Occupied Beds: " + takenCount);
        pauseForUser();
    }
    
    // Generates a full ward report
    public void createReport() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     WARD REPORT - Ward " + wardId);
        System.out.println("------------------------------------------------");
        
        int totalPatients = patientList.size();
        int inpatientTotal = 0;
        int outpatientTotal = 0;
        int emergencyTotal = 0;
        
        for (Patient p : patientList) {
            if (p.getCategory() == PatientCategory.INPATIENT) {
                inpatientTotal++;
            } else if (p.getCategory() == PatientCategory.OUTPATIENT) {
                outpatientTotal++;
            } else if (p.getCategory() == PatientCategory.EMERGENCY) {
                emergencyTotal++;
            }
        }
        
        boolean[] bedStatus = getBedOccupancy();
        int occupiedTotal = 0;
        for (boolean status : bedStatus) {
            if (status) occupiedTotal++;
        }
        
        double occupancyRate = (occupiedTotal / 20.0) * 100;
        
        System.out.println("Total Registered Patients: " + totalPatients);
        System.out.println("Inpatients: " + inpatientTotal);
        System.out.println("Outpatients: " + outpatientTotal);
        System.out.println("Emergency Patients: " + emergencyTotal);
        System.out.println("\nTotal Beds: 20");
        System.out.println("Occupied Beds: " + occupiedTotal);
        System.out.println("Available Beds: " + (20 - occupiedTotal));
        System.out.printf("Occupancy Percentage: %.2f%%\n", occupancyRate);
        
        System.out.println("------------------------------------------------");
        pauseForUser();
    }
    
    // Pauses execution until user presses Enter
    private void pauseForUser() {
        System.out.print("\nPress Enter to continue...");
        inputReader.nextLine();
    }
    
    // Exits the application
    public void closeApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
    
    // Test methods for unit testing
    public void addPatientDirect(Patient patient) {
        for (Patient p : patientList) {
            if (p.getPatientId().equals(patient.getPatientId())) {
                return;
            }
        }
        patientList.add(patient);
    }
    
    public void removePatientDirect(String id) {
        for (int position = 0; position < patientList.size(); position++) {
            if (patientList.get(position).getPatientId().equals(id)) {
                patientList.remove(position);
                return;
            }
        }
    }
    
    public Patient locatePatient(String id) {
        for (Patient p : patientList) {
            if (p.getPatientId().equals(id)) {
                return p;
            }
        }
        return null;
    }
    
    public int countPatients() {
        return patientList.size();
    }
    
    public String[] getBedIds() {
        return bedIdList;
    }   
}
