package com.vtd;

public class bai1_B {
	public static void main(String[] args) {
		int[][] a = { { 1, 4, 3, 12 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };

		int result = 1;

		for (int i = 0; i < 1; i++) {
			for (int j = 0; j < a[1].length; j++) {
				if (a[i][j] % 3 == 0) {
					result *= a[i][j];
				}
			}
		}

		System.out.println("Result = " + result);
	}
}
