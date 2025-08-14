package com.vtd;

import java.util.Scanner;

public class Bai1_A {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		nhapXuatMang(scanner);
	}

	private static void nhapXuatMang(Scanner scanner) {
		System.out.print("Nhap so hang: ");
		int n = scanner.nextInt();
		System.out.print("Nhap so cot: ");
		int m = scanner.nextInt();

		int[][] a = new int[n][m];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.print("Nhap hang " + (i + 1) + " cot " + (j + 1) + ": ");
				a[i][j] = scanner.nextInt();
			}
		}

		System.out.println("Mang 2 chieu vua nhap:");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				System.out.print(a[i][j] + "\t");
			}
			System.out.println();
		}
	}

}
