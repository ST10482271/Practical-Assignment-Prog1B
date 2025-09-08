/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.practicalassignment1_sectionb;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
class TicTacToe {

    static char[][] board;

    public TicTacToe() {
        board = new char[3][3]; //create board
        initBoard(); //inatialize board when board gets created
    }

    //inatalize board with spaces
    void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';//assign with empty character
            }
        }
    }

    static void displayBoard() {
        System.out.println("-------------");
        for (int i = 0; i < board.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " | "); //creating board
            }
            System.out.println();
            System.out.println("-------------");
        }

    }

    static void placeMark(int row, int col, char mark) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {//creating boundary so dont get out of bounds exception
            board[row][col] = mark; //to be able to place marks(X or O)on board
            //assigning a mark on board   
        } else {
            System.out.println("Invaild position");
        }
    }

    static boolean checkColWin() { //method for col win condition
        for (int j = 0; j <= 2; j++) { // for loop to iterate throught colums
            if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) { //verticals are equal (colums)
                return true;
            }
        }
        return false;
    }

    static boolean checkRowWin() { //method for row win condition
        for (int i = 0; i <= 2; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) { //horizontals are equal (rows)
                return true;
            }
        }
        return false;
    }

    static boolean checkDiagWin() { //method for row win condition
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2] || board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) { //diagonals are equal (cross words)
            return true;
        } else {
            return false;
        }
    }

}

abstract class player {

    String name;
    char mark;

    abstract void makeMove();

    boolean isValidMove(int row, int col) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {//is move within the boards boundary
            if (TicTacToe.board[row][col] == ' ') { //check if that space is emtpy so you can put char/mark there
                return true;
            }

        }
        return false;
    }
}

class HumanPlayer extends player {

    HumanPlayer(String name, char mark) { //to  inalize name and mark
        this.name = name;
        this.mark = mark;
    }

    void makeMove() { //
        Scanner s = new Scanner(System.in); // to get row and col input from user
        int row;
        int col;
        do { // to let user enter a mark until it is a vaild move  
            System.out.print("Please enter the row and colum: ");
            row = s.nextInt();
            col = s.nextInt();

        } while (!isValidMove(row, col));

        TicTacToe.placeMark(row, col, mark); //placing a mark when vaild move is true

    }

}

class CPUplayer extends player {

    CPUplayer(String name, char mark) { //to  inalize name and mark
        this.name = name;
        this.mark = mark;
    }

    void makeMove() { //
        Scanner s = new Scanner(System.in); // to get row and col input from user
        int row;
        int col;
        do { // to let computer  enter a mark until it is a vaild move  
            Random random = new Random();
            row = random.nextInt(3); //random numbers from 0-2
            col = random.nextInt(3);

        } while (!isValidMove(row, col));

        TicTacToe.placeMark(row, col, mark); //placing a mark when vaild move is true

    }

}

public class PracticalAssignment1_SectionB {

    public static void main(String[] args) {
        TicTacToe t = new TicTacToe();
        Scanner s = new Scanner(System.in);

        System.out.print("PLease enter your name player 1 (X): ");
        String player1 = s.nextLine();

        System.out.print("PLease enter your name player 2 (O): ");
        String player2 = s.nextLine();

        HumanPlayer p1 = new HumanPlayer(player1, 'X');
        HumanPlayer p2 = new HumanPlayer(player2, 'O');
       // CPUplayer p2 = new CPUplayer("CPU", 'O');

        //track current player who is playing
        player cp;
        cp = p1; //refernce type

        while (true) {
            System.out.println(cp.name + " " + "(" + cp.mark + ")" + " turn ");
            cp.makeMove();
            TicTacToe.displayBoard();
            if (TicTacToe.checkColWin() || TicTacToe.checkRowWin() || TicTacToe.checkDiagWin()) { //to check for ein
                System.out.println(cp.name + " has won");
                break;
            } else { //current player must change p1 to p2
                if (cp == p1) {
                    cp = p2;
                } else {
                    cp = p1;//exchaning turns
                }
            }
        }

    }
}
