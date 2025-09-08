/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicalassignment1;

import java.util.Objects;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Series {

    Scanner scan = new Scanner(System.in);
    int intage = 0;

    public void CaptureSeries(String[] arrID, String[] arrName, String[] arrAge, String[] arrEipNum, String id, String name, String age, String eip, int i) {
        System.out.println("Please enter the series ID: ");
        arrID[i] = scan.nextLine();

        System.out.println("Please enter series name: ");
        arrName[i] = scan.nextLine();

        do {
            System.out.println("Please enter age restrication:");
            String stringage = scan.nextLine();
            intage = Integer.parseInt(stringage);

        } while (intage < 2 || intage > 18); //checks age vaildation
        arrAge[i] = String.valueOf(intage);

        System.out.println("Please entre number of episodes for series" + " " + arrName[i] + ": ");
        arrEipNum[i] = scan.nextLine();

        System.out.println("Series ID:" + " " + arrID[i] + "\n" + "Series name: " + " " + arrName[i] + "\n" + "Series Age:" + " " + arrAge[i] + "\n" + "Number of episodes:" + " " + arrEipNum[i]);

        if (eip.equals("")) { //if number of episodes are blank series is not saved successfully
            System.out.println("Series successfully saved!!!");
        } else {
            System.out.println("error");
        }
    }

    public boolean SearchSeries(String[] arrID, String[] arrName, String[] arrAge, String[] arrEipNum, int size, String t) {
        boolean found = false;
        for (int i = 0; i < size; i++) { //for loop to interate throught array

            if (t.equals(arrID[i])) {
                System.out.println("Element found at index: " + i);
                System.out.println("Series ID: " + " " + arrID[i]);
                System.out.println("Series Name:" + " " + arrName[i]);
                System.out.println("Series Age:" + " " + arrAge[i]);
                System.out.println("Number of episodes:" + " " + arrEipNum[i]);
                found = true; // boolean turns true if id is found
                break;
            }
        }
        if (!found) { //NOT statement
            System.out.println("Series not found");
        }
        return true;

    }

    public void DeleteSeries(String[] arrID, String[] arrName, String[] arrAge, String[] arrEipNum, int size, String deleteID) {

        int indexToDelete = -1;

        for (int i = 0; i < size; i++) { //for loop to interate throught array
            if (Objects.equals(arrID[i], deleteID)) {
                indexToDelete = i; //looking for the delete ID position and intializing it
                System.out.println("the series that should be deleted is found at position" + " " + i);
                break;
            }

        }

        if (indexToDelete != -1) {
            for (int j = indexToDelete; j < size - 1; j++) { //shifting the elements one poistion up to remove the suggested(indexToDelete) one from memory
                arrID[j] = arrID[j + 1];
                arrName[j] = arrName[j + 1];
                arrAge[j] = arrAge[j + 1];
                arrEipNum[j] = arrEipNum[j + 1];
            }
            System.out.println("Series deleted successfully.");
        } else {
            System.out.println("Series ID not found.");
        }
    }

    public void UpdateSeries(String[] arrID, String[] arrName, String[] arrAge, String[] arrEipNum, int size) {
        System.out.print("Please enter the ID to update ");
        String updateID = scan.nextLine();
        int indexToUpdate = -1;

        for (int i = 0; i < size; i++) {
            if (Objects.equals(arrID[i], updateID)) {
                indexToUpdate = i;//looking for the update ID position and intializing it
                System.out.println("the series that should be updated is found at position" + " " + i);
                break;
            }

        }

        if (indexToUpdate != -1) { // entering the updated information if the update ID position is not -1
            System.out.println("Please enter the updated name for series " + arrName[indexToUpdate]);
            arrName[indexToUpdate] = scan.nextLine();

            System.out.println("Please enter the updated age restriction for series " + arrName[indexToUpdate]);
            arrAge[indexToUpdate] = scan.nextLine();

            System.out.println("Please enter the updated number of episodes for series " + arrName[indexToUpdate]);
            arrEipNum[indexToUpdate] = scan.nextLine();

            System.out.println("The updated version:");
            System.out.println("Series ID:" + " " + arrID[indexToUpdate]);
            System.out.println("Series Name:" + " " + arrName[indexToUpdate]);
            System.out.println("Series Age:" + " " + arrAge[indexToUpdate]);
            System.out.println("Number of episodes:" + " " + arrEipNum[indexToUpdate]);
        } else {
            System.out.println("Series ID not found.");
        }

    }

    public void SeriesReport(int size, String[] arrID, String[] arrName, String[] arrAge, String[] arrEipNum) {

        for (int i = 0; i < size; i++) { //for loop to interate throught array
            System.out.println("*******************");
            System.out.println("Series " + " " + (i + 1) + "\n " + " Series ID: " + " " + arrID[i] + "\n" + "Series Name:" + " " + arrName[i] + "\n" + "Series Age:" + " " + arrAge[i] + "\n" + "Number of eipsodes:" + " " + arrEipNum[i] + "\n");
        }

    }

    public String ExitSeriesApplication() {
        System.out.println(" Please enter any character except 1 to exit application: "); //same as start menu
        String exit = scan.nextLine();
        return exit;
    }

}
