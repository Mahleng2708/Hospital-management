/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medicare;

import java.util.Scanner;

/**
 *
 * @author hleng
 */
public class MediCare { 
    
  

    public static void main(String[] args) {
    HospitalWard wardHandler = new HospitalWard();
        Scanner scannerReader = new Scanner(System.in);
        boolean keepRunning = true;
        
        System.out.println("--------------------------------------");
        System.out.println("     WELCOME TO MEDICARE HOSPITAL");
        System.out.println("--------------------------------------");
        System.out.println("     Patient Admission System");
        System.out.println("--------------------------------------");
        
        while (keepRunning) {
            
            wardHandler.showMenu();
            String inputChoice = scannerReader.nextLine();
            
            if (inputChoice.equals("1")) {
                wardHandler.registerNewPatient();
            } 
            else if (inputChoice.equals("2")) {
                wardHandler.searchForPatient();
            } 
            else if (inputChoice.equals("3")) {
                wardHandler.modifyPatient();
            } 
            else if (inputChoice.equals("4")) {
                wardHandler.removePatient();
            } 
            else if (inputChoice.equals("5")) {
                wardHandler.showAllPatients();
            } 
            else if (inputChoice.equals("6")) {
                wardHandler.assignBed();
            } 
            else if (inputChoice.equals("7")) {
                wardHandler.freeBed();
            } 
            else if (inputChoice.equals("8")) {
                wardHandler.showWardMap();
            } 
            else if (inputChoice.equals("9")) {
                wardHandler.showFreeBeds();
            } 
            else if (inputChoice.equals("10")) {
                wardHandler.showTakenBeds();
            } 
            else if (inputChoice.equals("11")) {
                wardHandler.createReport();
            } 
            else if (inputChoice.equals("12")) {
                System.out.println("--------------------------------------");
                System.out.println("     THANK YOU FOR USING");
                System.out.println("     MEDICARE HOSPITAL SYSTEM");
                System.out.println("--------------------------------------");
                wardHandler.closeApplication();
                keepRunning = false;
            } 
            else {
                System.out.println("Invalid choice. Please enter a number between 1 and 12.");
            }
        }
        
        scannerReader.close();
    }
    }

