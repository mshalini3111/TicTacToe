package com.srm.java;

public class TicTacToe9 {
	public class TicTacToe {

	    static char[][] board = {
	            {'X', 'X', 'X'},
	            {'O', ' ', 'O'},
	            {' ', ' ', ' '}
	    };

	    public static void main(String[] args) {

	        char player = 'X';

	        if (hasWon(player)) {
	            System.out.println("Player " + player + " has won!");
	        } else {
	            System.out.println("Player " + player + " has not won.");
	        }
	    }

	    /**
	     * Checks all possible winning patterns:
	     * Rows, Columns, Diagonals
	     */
	    static boolean hasWon(char symbol) {

	        // Check Rows
	        for (int i = 0; i < 3; i++) {
	            if (board[i][0] == symbol &&
	                board[i][1] == symbol &&
	                board[i][2] == symbol) {
	                return true;
	            }
	        }

	        // Check Columns
	        for (int j = 0; j < 3; j++) {
	            if (board[0][j] == symbol &&
	                board[1][j] == symbol &&
	                board[2][j] == symbol) {
	                return true;
	            }
	        }

	        // Check Main Diagonal
	        if (board[0][0] == symbol &&
	            board[1][1] == symbol &&
	            board[2][2] == symbol) {
	            return true;
	        }

	        // Check Anti-Diagonal
	        if (board[0][2] == symbol &&
	            board[1][1] == symbol &&
	            board[2][0] == symbol) {
	            return true;
	        }

	        return false;
	    }
	}

}
