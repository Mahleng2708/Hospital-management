/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
  package com.mycompany.medicare;


import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

public class test {
    
    private HospitalWard wardSystem;
    private Patient patientOne;
    private Inpatient patientTwo;
    
    public test() {
    }
    
    @BeforeClass
    public static void startTests() {
        System.out.println("--- UNIT TESTS START ---");
    }
    
    @AfterClass
    public static void finishTests() {
        System.out.println("--- UNIT TESTS END ---");
    }
    
    @Before
    public void initialize() {
        wardSystem = new HospitalWard();
        patientOne = new Patient("P010", "Siya", "Kolisi", 35, "Male", "Fever", PatientCategory.OUTPATIENT);
        patientTwo = new Inpatient("P020", "Caster", "Semenya", 28, "Female", "Surgery", 1, "B05");
    }
    
    @After
    public void cleanUp() {
        wardSystem = null;
        patientOne = null;
        patientTwo = null;
    }
    
    @Test
    public void testRegisterPatient() {
        System.out.println("--- Test: Register Patient ---");
        wardSystem.registerPatientDirect(patientOne);
        assertEquals(1, wardSystem.getPatientCount());
        System.out.println("Test passed");
    }
    
    @Test
    public void testFindPatient() {
        System.out.println("--- Test: Find Patient ---");
        wardSystem.registerPatientDirect(patientOne);
        Patient result = wardSystem.findPatient("P010");
        assertNotNull(result);
        assertEquals("Siya", result.getFirstName());
        assertEquals("Kolisi", result.getLastName());
        System.out.println("Test passed");
    }
    
    @Test
    public void testFindPatientNotFound() {
        System.out.println("--- Test: Patient Not Found ---");
        wardSystem.registerPatientDirect(patientOne);
        Patient result = wardSystem.findPatient("P999");
        assertNull(result);
        System.out.println("Test passed");
    }
    
    @Test
    public void testDeletePatient() {
        System.out.println("--- Test: Delete Patient ---");
        wardSystem.registerPatientDirect(patientOne);
        wardSystem.deletePatientDirect("P010");
        assertNull(wardSystem.findPatient("P010"));
        assertEquals(0, wardSystem.getPatientCount());
        System.out.println("Test passed");
    }
    
    @Test
    public void testGetAvailableBed() {
        System.out.println("--- Test: Get Available Bed ---");
        wardSystem.registerPatientDirect(patientTwo);
        String bed = wardSystem.getAvailableBed();
        assertNotNull(bed);
        System.out.println("Test passed");
    }
    
    @Test
    public void testGetOccupiedBeds() {
        System.out.println("--- Test: Get Occupied Beds ---");
        wardSystem.registerPatientDirect(patientTwo);
        patientTwo.setBedNumber("B05");
        boolean[] occupied = wardSystem.getOccupiedBeds();
        assertNotNull(occupied);
        assertEquals(20, occupied.length);
        
        boolean found = false;
        for (int i = 0; i < 20; i++) {
            if (wardSystem.getBedNumbers()[i].equals("B05")) {
                assertTrue(occupied[i]);
                found = true;
                break;
            }
        }
        assertTrue(found);
        System.out.println("Test passed");
    }
    
    @Test
    public void testPreventDuplicatePatientId() {
        System.out.println("--- Test: Prevent Duplicate ID ---");
        wardSystem.registerPatientDirect(patientOne);
        Patient duplicate = new Patient("P010", "Charlize", "Theron", 45, "Female", "Cold", PatientCategory.OUTPATIENT);
        wardSystem.registerPatientDirect(duplicate);
        assertEquals(1, wardSystem.getPatientCount());
        System.out.println("Test passed");
    }
    
    @Test
    public void testPatientInfo() {
        System.out.println("--- Test: Patient Info ---");
        assertEquals("P010", patientOne.getPatientId());
        assertEquals("Siya", patientOne.getFirstName());
        assertEquals("Kolisi", patientOne.getLastName());
        assertEquals(35, patientOne.getAge());
        assertEquals("Male", patientOne.getGender());
        assertEquals("Fever", patientOne.getMedicalCondition());
        assertEquals(PatientCategory.OUTPATIENT, patientOne.getCategory());
        System.out.println("Test passed");
    }
    
    @Test
    public void testInpatientInfo() {
        System.out.println("--- Test: Inpatient Info ---");
        assertEquals("P020", patientTwo.getPatientId());
        assertEquals("Caster", patientTwo.getFirstName());
        assertEquals("Semenya", patientTwo.getLastName());
        assertEquals(28, patientTwo.getAge());
        assertEquals("Female", patientTwo.getGender());
        assertEquals("Surgery", patientTwo.getMedicalCondition());
        assertEquals(PatientCategory.INPATIENT, patientTwo.getCategory());
        assertEquals(1, patientTwo.getWardNumber());
        assertEquals("B05", patientTwo.getBedNumber());
        System.out.println("Test passed");
    }
    
    @Test
    public void testDisplayDetails() {
        System.out.println("--- Test: Display Details ---");
        String info = patientOne.displayDetails();
        assertTrue(info.contains("Patient ID: P010"));
        assertTrue(info.contains("Name: Siya Kolisi"));
        assertTrue(info.contains("Age: 35"));
        assertTrue(info.contains("Gender: Male"));
        assertTrue(info.contains("Medical Condition: Fever"));
        assertTrue(info.contains("Category: OUTPATIENT"));
        System.out.println("Test passed");
    }
    
    @Test
    public void testInpatientDisplayDetails() {
        System.out.println("--- Test: Inpatient Display ---");
        String info = patientTwo.displayDetails();
        assertTrue(info.contains("Patient ID: P020"));
        assertTrue(info.contains("Name: Caster Semenya"));
        assertTrue(info.contains("Category: INPATIENT"));
        assertTrue(info.contains("Ward Number: 1"));
        assertTrue(info.contains("Bed Number: B05"));
        System.out.println("Test passed");
    }
    
    @Test
    public void testGetFullName() {
        System.out.println("--- Test: Full Name ---");
        assertEquals("Siya Kolisi", patientOne.getFullName());
        assertEquals("Caster Semenya", patientTwo.getFullName());
        System.out.println("Test passed");
    }
    
    @Test
    public void testPatientCount() {
        System.out.println("--- Test: Patient Count ---");
        assertEquals(0, wardSystem.getPatientCount());
        wardSystem.registerPatientDirect(patientOne);
        assertEquals(1, wardSystem.getPatientCount());
        wardSystem.registerPatientDirect(patientTwo);
        assertEquals(2, wardSystem.getPatientCount());
        System.out.println("Test passed");
    }
    
    @Test
    public void testPatientSetters() {
        System.out.println("--- Test: Patient Setters ---");
        patientOne.setFirstName("Trevor");
        patientOne.setLastName("Noah");
        patientOne.setAge(32);
        patientOne.setGender("Male");
        patientOne.setMedicalCondition("Cold");
        patientOne.setCategory(PatientCategory.EMERGENCY);
        
        assertEquals("Trevor", patientOne.getFirstName());
        assertEquals("Noah", patientOne.getLastName());
        assertEquals(32, patientOne.getAge());
        assertEquals("Male", patientOne.getGender());
        assertEquals("Cold", patientOne.getMedicalCondition());
        assertEquals(PatientCategory.EMERGENCY, patientOne.getCategory());
        System.out.println("Test passed");
    }
    
    @Test
    public void testInpatientSetters() {
        System.out.println("--- Test: Inpatient Setters ---");
        patientTwo.setWardNumber(2);
        patientTwo.setBedNumber("B10");
        
        assertEquals(2, patientTwo.getWardNumber());
        assertEquals("B10", patientTwo.getBedNumber());
        System.out.println("Test passed");
    }
}
    

