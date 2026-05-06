package com.srm.java;

public class TicTacToe6 {
	public class TicTacToe {

	    static char[][] board = new char[3][3];

	    public static void main(String[] args) {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                board[i][j] = '-';
	            }
	        }
	        placeMove(0, 0, 'X');

	       
	        System.out.println(board[0][0]);

	       
	        printBoard();
	    }

	    static void placeMove(int row, int col, char symbol) {
	        board[row][col] = symbol;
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

}
