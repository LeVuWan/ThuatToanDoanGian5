package com.vtd;

public class bai2_hinh1 {
	public static void main(String[] args) {
		int[][] a = new int[6][6];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if (i == 0 || i == a.length - 1 || j == 0 || j == a[i].length - 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}
