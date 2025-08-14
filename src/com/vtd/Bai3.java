package com.vtd;

import java.util.Scanner;

public class Bai3 {
	static int kichThuocBanCo = 30;
	static char[][] banCo = new char[kichThuocBanCo + 1][kichThuocBanCo + 1];
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Chào mừng đến với cờ caro");

		boolean daCoNguoiChienThang = false;

		while (!daCoNguoiChienThang) {
			moiNguoiDanh('X');
			if (nguoiDaThang('X')) {
				daCoNguoiChienThang = true;
				break;
			}
			moiNguoiDanh('O');
			if (nguoiDaThang('O')) {
				daCoNguoiChienThang = true;
				break;
			}
		}
	}

	private static boolean nguoiDaThang(char nguoiChoi) {
		return nguoiDaThangHangNgang(nguoiChoi) || nguoiDaThangHangDoc(nguoiChoi)
				|| nguoiDaThangDuongCheoChinh(nguoiChoi) || nguoiDaThangDuongCheoPhu(nguoiChoi);
	}

	private static boolean nguoiDaThangHangNgang(char nguoiChoi) {
		for (int row = 1; row <= kichThuocBanCo; row++) {
			for (int col = 1; col <= kichThuocBanCo - 4; col++) {
				if (banCo[row][col] == nguoiChoi && banCo[row][col + 1] == nguoiChoi && banCo[row][col + 2] == nguoiChoi
						&& banCo[row][col + 3] == nguoiChoi && banCo[row][col + 4] == nguoiChoi) {
					System.out.println(nguoiChoi + " đã chiến thắng!");
					return true;
				}
			}
		}
		return false;
	}

	private static boolean nguoiDaThangHangDoc(char nguoiChoi) {
		for (int row = 1; row <= kichThuocBanCo - 4; row++) {
			for (int col = 1; col <= kichThuocBanCo; col++) {
				if (banCo[row][col] == nguoiChoi && banCo[row + 1][col] == nguoiChoi && banCo[row + 2][col] == nguoiChoi
						&& banCo[row + 3][col] == nguoiChoi && banCo[row + 4][col] == nguoiChoi) {
					System.out.println(nguoiChoi + " đã chiến thắng!");
					return true;
				}
			}
		}
		return false;
	}

	private static boolean nguoiDaThangDuongCheoChinh(char nguoiChoi) {
		for (int row = 1; row <= kichThuocBanCo - 4; row++) {
			for (int col = 1; col <= kichThuocBanCo - 4; col++) {
				if (banCo[row][col] == nguoiChoi && banCo[row + 1][col + 1] == nguoiChoi
						&& banCo[row + 2][col + 2] == nguoiChoi && banCo[row + 3][col + 3] == nguoiChoi
						&& banCo[row + 4][col + 4] == nguoiChoi) {
					System.out.println(nguoiChoi + " đã chiến thắng!");
					return true;
				}
			}
		}
		return false;
	}

	private static boolean nguoiDaThangDuongCheoPhu(char nguoiChoi) {
		for (int row = 1; row <= kichThuocBanCo - 4; row++) {
			for (int col = 5; col <= kichThuocBanCo; col++) { 
				if (banCo[row][col] == nguoiChoi && banCo[row + 1][col - 1] == nguoiChoi
						&& banCo[row + 2][col - 2] == nguoiChoi && banCo[row + 3][col - 3] == nguoiChoi
						&& banCo[row + 4][col - 4] == nguoiChoi) {
					System.out.println(nguoiChoi + " đã chiến thắng!");
					return true;
				}
			}
		}
		return false;
	}

	private static void moiNguoiDanh(char nguoiChoi) {
		boolean done = false;
		do {
			System.out.println("Mời nhập tọa độ hàng cho " + nguoiChoi + ":");
			int row = sc.nextInt();
			System.out.println("Mời nhập tọa độ cột cho " + nguoiChoi + ":");
			int col = sc.nextInt();

			if (row < 1 || row > kichThuocBanCo || col < 1 || col > kichThuocBanCo) {
				continue;
			}
			if (banCo[row][col] == 'X' || banCo[row][col] == 'O') {
				continue;
			}

			banCo[row][col] = nguoiChoi;
			done = true;
			inBanCo();
		} while (!done);
	}

	private static void inBanCo() {
		for (int row = 1; row <= kichThuocBanCo; row++) {
			for (int col = 1; col <= kichThuocBanCo; col++) {
				System.out.print(((banCo[row][col] != 'X' && banCo[row][col] != 'O') ? "-" : banCo[row][col]) + "|");
			}
			System.out.println();
		}
	}
}
