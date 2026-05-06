package com.srm.java;
import java.util.Scanner;
public class TicTacToe8 {
	
	static char[][] board = {
	            {' ', ' ', ' '},
	            {' ', ' ', ' '},
	            {' ', ' ', ' '}
	    };

	    static boolean isPlayerXTurn = true;
	    static boolean gameOver = false;

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        while (!gameOver) {
	            printBoard();

	            char currentPlayer = isPlayerXTurn ? 'X' : 'O';
	            System.out.println("Player " + currentPlayer + " turn");

	            System.out.print("Enter row (0-2): ");
	            int row = sc.nextInt();
	            System.out.print("Enter col (0-2): ");
	            int col = sc.nextInt();

	            // Validate move
	            if (board[row][col] == ' ') {
	                board[row][col] = currentPlayer;
	            } else {
	                System.out.println("Cell already occupied! Try again.");
	                continue;
	            }

	            // Check win
	            if (checkWin(currentPlayer)) {
	                printBoard();
	                System.out.println("Player " + currentPlayer + " wins!");
	                gameOver = true;
	            }
	            // Check draw
	            else if (isBoardFull()) {
	                printBoard();
	                System.out.println("Game is a draw!");
	                gameOver = true;
	            }
	            // Switch turn
	            else {
	                isPlayerXTurn = !isPlayerXTurn;
	            }
	        }

	        sc.close();
	    }

	    static void printBoard() {
	        System.out.println("\nBoard:");
	        for (int i = 0; i < 3; i++) {
	            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
	            if (i < 2) System.out.println("--+---+--");
	        }
	        System.out.println();
	    }

	    static boolean checkWin(char player) {
	        // Rows & Columns
	        for (int i = 0; i < 3; i++) {
	            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
	                return true;
	            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
	                return true;
	        }

	        // Diagonals
	        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
	            return true;
	        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
	            return true;

	        return false;
	    }

	    static boolean isBoardFull() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (board[i][j] == ' ')
	                    return false;
	            }
	        }
	        return true;
	    }
	}
