package com.vtd;

import java.util.Scanner;

public class Bai3 {
	private static char[][] board = new char[30][30];

	private static char currentPlayer = 'X';

	public static void main(String[] args) {
		khoiTaoBanCo(board);
		hienThiBanCo(board);

		while (true) {
			// chon nguoi choi

			nguoiChoiHienTai();

			// hien thi lai ban co
			hienThiBanCo(board);

			// kiem tra win

			if (checkWin()) {
				System.out.println("Nguoi choi " + currentPlayer + " Win");
				break;
			}

			// kiem tra hoa

			if (checkBoardFull()) {
				System.out.println("Hòa!");

				break;
			}

			// doi nguoi choi
			swichPlayer();

		}
	}

	private static void swichPlayer() {
		currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
	}

	private static boolean checkWin() {

		for (int col = 0; col < board.length; col++) {
			for (int row = 0; row < board[col].length - 5; row++) {
				if (checkLine(board[col][row], board[col][row + 1], board[col][row + 2], board[col][row + 3],
						board[col][row + 4])) {

					return true;

				}
			}
		}

		for (int col = 0; col < board[0].length; col++) {
			for (int row = 0; row <= board.length - 5; row++) {
				if (checkLine(board[row][col], board[row + 1][col], board[row + 2][col], board[row + 3][col],
						board[row + 4][col])) {
					return true;

				}
			}
		}

		for (int row = 0; row <= board.length - 5; row++) {
			for (int col = 0; col <= board[0].length - 5; col++) {
				if (checkLine(board[row][col], board[row + 1][col + 1], board[row + 2][col + 2],
						board[row + 3][col + 3], board[row + 4][col + 4])) {
					return true;
				}
			}
		}

		for (int row = 0; row <= board.length - 5; row++) {
			for (int col = 4; col < board[0].length; col++) {
				if (checkLine(board[row][col], board[row + 1][col - 1], board[row + 2][col - 2],
						board[row + 3][col - 3], board[row + 4][col - 4])) {
					return true;
				}
			}
		}
		return false;
	}

	private static boolean checkLine(char c, char d, char e, char f, char g) {
		return c != ' ' && c == d && d == e && e == f && f == g;
	}

	private static void nguoiChoiHienTai() {
		Scanner scanner = new Scanner(System.in);
		int row, col;

		while (true) {
			System.out.print("Nguoi choi chon hang: ");
			row = scanner.nextInt() - 1;

			System.out.print("Nguoi choi chon cot: ");
			col = scanner.nextInt() - 1;

			if (isValidMove(row, col)) {
				board[row][col] = currentPlayer;
				break;
			} else {
				System.out.println("Cot va hang khong hop le");
			}
		}
	}

	private static boolean isValidMove(int row, int col) {
		return row >= 0 && row < 30 && col >= 0 && col < 30 && board[row][col] == ' ';
	}

	private static void khoiTaoBanCo(char[][] board) {
		for (int i = 0; i < board.length; i++) {

			for (int j = 0; j < board[i].length; j++) {

				board[i][j] = ' ';
			}
		}
	}

	private static void hienThiBanCo(char[][] board) {

		System.out.print("    ");
		for (int j = 0; j < board[0].length; j++) {
			System.out.printf("%2d ", j);
		}
		System.out.println();

		for (int i = 0; i < board.length; i++) {
			System.out.printf("%2d  ", i);
			for (int j = 0; j < board[i].length; j++) {
				if (board[i][j] == ' ') {
					System.out.print(".  ");
				} else {
					System.out.print(board[i][j] + "  ");
				}
			}
			System.out.println();
		}
	}

	private static boolean checkBoardFull() {
		for (int i = 0; i < 30; i++) {

			for (int j = 0; j < 30; j++) {

				if (board[i][j] == ' ') {

					return false;

				}

			}

		}

		return true;

	};
}
