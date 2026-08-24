/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.medicare;

/**
 *
 * @author hleng
 */
class BedManagement {
 private String[][] wardBeds;
    private String[] allBedNumbers;
    private int wardId;
    
    public BedManagement() {
        this.wardBeds = new String[4][5];
        this.allBedNumbers = new String[20];
        this.wardId = 1;
        setupBeds();
    }
    
    private void setupBeds() {
        int bedCounter = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                bedCounter++;
                String bedLabel = String.format("B%02d", bedCounter);
                wardBeds[row][col] = bedLabel;
                allBedNumbers[bedCounter - 1] = bedLabel;
            }
        }
    }
    
    public String findAvailableBed() {
        boolean[] bedStatus = checkOccupiedBeds();
        for (int position = 0; position < allBedNumbers.length; position++) {
            if (!bedStatus[position]) {
                return allBedNumbers[position];
            }
        }
        return null;
    }
    
    public boolean[] checkOccupiedBeds() {
        boolean[] occupied = new boolean[20];
        return occupied;
    }
    
    public void showWardMap() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     WARD MAP - Ward " + wardId);
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = checkOccupiedBeds();
        int position = 0;
        
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                String bedName = wardBeds[row][col];
                boolean isTaken = bedStatus[position];
                String bedState = isTaken ? "[OCCUPIED]" : "[FREE]";
                System.out.printf("%-12s %-12s", bedName, bedState);
                position++;
            }
            System.out.println();
        }
    }
    
    public void showFreeBeds() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     FREE BEDS");
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = checkOccupiedBeds();
        int freeCount = 0;
        
        for (int position = 0; position < allBedNumbers.length; position++) {
            if (!bedStatus[position]) {
                System.out.println(allBedNumbers[position] + " - FREE");
                freeCount++;
            }
        }
        
        System.out.println("\nTotal Free Beds: " + freeCount);
    }
    
    public void showTakenBeds() {
        System.out.println("\n------------------------------------------------");
        System.out.println("     TAKEN BEDS");
        System.out.println("------------------------------------------------");
        
        boolean[] bedStatus = checkOccupiedBeds();
        int takenCount = 0;
        
        for (int position = 0; position < allBedNumbers.length; position++) {
            if (bedStatus[position]) {
                System.out.println(allBedNumbers[position] + " - TAKEN");
                takenCount++;
            }
        }
        
        System.out.println("\nTotal Taken Beds: " + takenCount);
    }
    
    public String[][] getWardBeds() {
        return wardBeds;
    }
    
    public String[] getAllBedNumbers() {
        return allBedNumbers;
    }
    
    public int getWardId() {
        return wardId;
    }
    
    public void setWardId(int wardId) {
        this.wardId = wardId;
    } 
}
