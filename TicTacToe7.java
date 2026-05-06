package com.srm.java;
import java.util.Random;
public class TicTacToe7 {
	    static char[][] board = {
	        {'-', '-', '-'},
	        {'-', '-', '-'},
	        {'-', '-', '-'}
	    };

	    static char computerSymbol = 'O';

	    public static void main(String[] args) {
	        computerMove();
	        printBoard();
	    }
	    static void computerMove() {
	        Random rand = new Random();
	        int slot;
	        int row, col;

	        while (true) {
	            slot = rand.nextInt(9) + 1; 

	            
	            row = (slot - 1) / 3;
	            col = (slot - 1) % 3;

	            if (isValidMove(row, col)) {
	                board[row][col] = computerSymbol;
	                System.out.println("Computer chose slot: " + slot);
	                break;
	            }
	        }
	    }
	    static boolean isValidMove(int row, int col) {
	        return row >= 0 && row < 3 &&
	               col >= 0 && col < 3 &&
	               board[row][col] == '-';
	    }
	    static void printBoard() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(board[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
	}

