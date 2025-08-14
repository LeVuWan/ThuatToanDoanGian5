package com.vtd;

import java.util.Arrays;

public class bai_C {
	public static void main(String[] args) {
		int[][] a = { { 1, 4, 3, 12 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };

		int[] x = new int[a.length];

		for (int i = 0; i < a.length; i++) {
			int max = a[i][0];
			for (int j = 1; j < a[i].length; j++) {
				if (a[i][j] > max) {
					max = a[i][j];
				}
			}
			x[i] = max;
		}

		System.out.println("Result: " + Arrays.toString(x));
	}
}
