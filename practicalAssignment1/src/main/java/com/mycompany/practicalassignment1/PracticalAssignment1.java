/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.practicalassignment1;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class PracticalAssignment1 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner scan = new Scanner(System.in);

        Series objSeries = new Series();

        int size = 0;
        String[] seriesID = new String[0];
        String[] seriesName = new String[0];
        String[] seriesAge = new String[0];
        String[] seriesEpisodeNum = new String[0];

        String ID = "";
        String Name = "";
        String Age = "";
        String NumofEip = "";
        String startOption;
        do{
        System.out.println("LATEST SERIES 2025");
        System.out.println("*************************");
        System.out.println("Enter 1 to lauch menu or any other key to exit");
         startOption  = scan.nextLine();
        } while(startOption.matches("[a-zA-Z2-9!@#$%^&*()_+=-{};:'<>,./?]+"));
        

       // startOption = scan.nextLine();

        do {
            if (startOption.equals("1")) {

                System.out.println("Please select one of the following menu items" + "\n" + "1) Capture a new series" + "\n" + "2) Search for a series" + "\n" + "3) Update series age restiction" + "\n" + "4) Delete a series" + "\n" + "5) Print series report-2025" + "\n" + "6) Exit application");
                int decisionOption = scan.nextInt(); //getting what the user's decision on what to do 
                // scan.nextInt();

                if (decisionOption == 1) {
                    System.out.println("CAPTURE A NEW SERIES");
                    System.out.println("***********************");
                    System.out.println("How many series are you capturing?");// to set size of the array
                    size = scan.nextInt();
                    //scan.nextInt();
                    seriesID = new String[size];
                    seriesName = new String[size];
                    seriesAge = new String[size];
                    seriesEpisodeNum = new String[size];

                    for (int i = 0; i < size; i++) {
                        objSeries.CaptureSeries(seriesID, seriesName, seriesAge, seriesEpisodeNum, ID, Name, Age, NumofEip, i);

                    }

                } else if (decisionOption == 2) {

                    System.out.println("Enter the series id to search: ");
                    scan.nextLine();
                    String targetID = scan.nextLine();

                    objSeries.SearchSeries(seriesID, seriesName, seriesAge, seriesEpisodeNum, size, targetID);

                } else if (decisionOption == 3) {

                    objSeries.UpdateSeries(seriesID, seriesName, seriesAge, seriesEpisodeNum, size);

                } else if (decisionOption == 4) {
                    System.out.println("Please enter the series ID that should be deleted:");
                    scan.nextLine();
                    String deleteID = scan.nextLine();

                    objSeries.DeleteSeries(seriesID, seriesName, seriesAge, seriesEpisodeNum, size, deleteID);

                } else if (decisionOption == 5) {

                    objSeries.SeriesReport(size, seriesID, seriesName, seriesAge, seriesEpisodeNum);

                } else if (decisionOption == 6 && objSeries.ExitSeriesApplication().matches("[a-zA-Z2-9!@#$%^&*()_+=-{};:'<>,./?]+")) {
                    System.out.println("Thank you for using this program");
                    break;

                } else if (startOption.matches("[a-zA-Z!@#$%^&*()_+=-{};:'<>,./?]+")) {
                    System.out.println("Thank you for using this program");

                } else {
                    System.out.println("Choose a correct option");
                }
            } else {
                System.out.println("Thank you for using this program");
            }
        } while (startOption.equals("1") || startOption.equals("2") || startOption.equals("3") || startOption.equals("4") || startOption.equals("4") || startOption.equals("5"));

    }
}
