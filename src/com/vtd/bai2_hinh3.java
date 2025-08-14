package com.vtd;

public class bai2_hinh3 {
	public static void main(String[] args) {
		int[][] a = new int[4][6];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				if (i % 2 == 0) {
					System.out.print("A");
				} else {
					System.out.print("B");
				}
			}
			System.out.println();
		}
	}
}
