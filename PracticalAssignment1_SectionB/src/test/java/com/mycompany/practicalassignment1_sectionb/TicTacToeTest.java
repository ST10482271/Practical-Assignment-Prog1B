/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.practicalassignment1_sectionb;

import static com.mycompany.practicalassignment1_sectionb.TicTacToe.checkColWin;
import static com.mycompany.practicalassignment1_sectionb.TicTacToe.checkDiagWin;
import static com.mycompany.practicalassignment1_sectionb.TicTacToe.checkRowWin;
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
public class TicTacToeTest {
    private TicTacToe game;
     char[][] board;
     
    public TicTacToeTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        
        game = new TicTacToe();
        board = new char[3][3];
    

    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of initBoard method, of class TicTacToe.
     */
   

    /**
     * Test of displayBoard method, of class TicTacToe.
     */
   
    /**
     * Test of placeMark method, of class TicTacToe.
     */
    @Test
    public void testPlaceMark() {
       game.placeMark(0, 0, 'X'); // Place 'X' at the first row, first column
       assertEquals('X', TicTacToe.board[0][0]); // Check if 'X' is placed correctly
      game.placeMark(0, 0, 'O'); // Attempt to place 'O' on the occupied space
    assertEquals('X', TicTacToe.board[0][0]);
        // TODO review the generated test code and remove the default call to fail.
       
   }

    /**
     * Test of checkColWin method, of class TicTacToe.
     */
    @Test
    public void testCheckColWin() {
        System.out.println("checkColWin");
          //Test case where there is a winning column
       //board[0][0] = 'X';
      // board[1][0] = 'X';
       //board[2][0] = 'X';
     // assertTrue(checkColWin());

        // Test case where there is no winning column
        board[0][1] = 'O';
        board[1][1] = 'X';
        board[2][1] = 'O';
        assertFalse(checkColWin());

        // Test case with empty column
        board[0][2] = ' ';
        board[1][2] = ' ';
        board[2][2] = ' ';
        assertFalse(checkColWin());
        
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkRowWin method, of class TicTacToe.
     */
    @Test
    public void testCheckRowWin() {
        System.out.println("checkRowWin");
      // board[0][0] = 'X';
       // board[0][1] = 'X';
       // board[0][2] = 'X';
       // assertTrue(checkRowWin());
        
        // Test case where there is no winning row
        board[1][0] = 'O';
        board[1][1] = 'X';
        board[1][2] = 'O';
        assertFalse(checkRowWin());

        // Test case with empty row
        board[2][0] = ' ';
        board[2][1] = ' ';
        board[2][2] = ' ';
        assertFalse(checkRowWin());
        
       

        
       
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of checkDiagWin method, of class TicTacToe.
     */
    @Test
    public void testCheckDiagWin() {
        System.out.println("checkDiagWin");
       board[0][0] = 'X';
       board[1][1] = 'X';
       board[2][2] = 'X';
        assertTrue(checkDiagWin());
        
        board[0][2] = 'O';
        board[1][1] = 'O';
        board[2][0] = 'O';
        assertTrue(checkDiagWin());
       
        
    }
    
     @Test
    void testInvalidPosition() {
        game.placeMark(-1, -1, 'X'); // Invalid position
        assertEquals(' ', TicTacToe.board[0][0]); // Should remain empty
    }
    
}
