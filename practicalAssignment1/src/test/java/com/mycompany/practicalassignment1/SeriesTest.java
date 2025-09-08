/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.practicalassignment1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesTest {

    Series objS = new Series();

    public SeriesTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }

    /**
     * Test of CaptureSeries method, of class Series.
     */
    @org.junit.jupiter.api.Test
    public void TestSeriesAgeRestriction_SeriesAgeVaild() {
        System.out.println("CaptureSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"12"};
        String id = "";
        String name = "";
        String age = "";
        String eip = "";
        int i = 0;
        Series instance = new Series();
        instance.CaptureSeries(arrID, arrName, arrAge, arrEipNum, id, name, age, eip, i);
        // TODO review the generated test code and remove the default call to fail.

    }

    @org.junit.jupiter.api.Test
    public void TestSeriesAgeRestriction_SeriesAgeInVaild() {
        System.out.println("CaptureSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"24"};
        String id = "";
        String name = "";
        String age = "";
        String eip = "";
        int i = 0;
        Series instance = new Series();
        instance.CaptureSeries(arrID, arrName, arrAge, arrEipNum, id, name, age, eip, i);
        // TODO review the generated test code and remove the default call to fail.

    }

    /**
     * Test of SearchSeries method, of class Series.
     */
    @org.junit.jupiter.api.Test
    public void TestSearchSeries() {
        System.out.println("SearchSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"5"};
        int size = 0;
        String t = "123"; //should return series found cause same as arrID
        Series instance = new Series();
        instance.SearchSeries(arrID, arrName, arrAge, arrEipNum, size, t);
        // TODO review the generated test code and remove the default call to fail.

    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        System.out.println("SearchSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"5"};
        int size = 0;
        String t = "124"; //return not found because not same as arrID
        Series instance = new Series();
        instance.SearchSeries(arrID, arrName, arrAge, arrEipNum, size, t);
        // TODO review the generated test code and remove the default call to fail.

    }

    /**
     * Test of DeleteSeries method, of class Series.
     */
    @org.junit.jupiter.api.Test
    public void TestDeleteSeries() {
        System.out.println("DeleteSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"5"};
        int size = 0;
        String deleteID = "123"; //should remove series from memory cause same as arrID(Should say series deleted sucsessfully)
        Series instance = new Series();
        instance.DeleteSeries(arrID, arrName, arrAge, arrEipNum, size, deleteID);
        // TODO review the generated test code and remove the default call to fail.

    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        System.out.println("DeleteSeries");
        String[] arrID = {"123"};
        String[] arrName = {"cool cats"};
        String[] arrAge = {"12"};
        String[] arrEipNum = {"5"};
        int size = 0;
        String deleteID = "124"; //should return series not found cause not same as arrID 
        Series instance = new Series();
        instance.DeleteSeries(arrID, arrName, arrAge, arrEipNum, size, deleteID);
        // TODO review the generated test code and remove the default call to fail.
    }

}