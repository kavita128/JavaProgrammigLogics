package Arraysprogramminglogics;

import java.util.Arrays;

public class nthLargestAdnthSmallestArray {

	public static void main(String[] args) {
		int[] arr = { 10, 5, 20, 8, 15 };
		int n = 2;

		Arrays.sort(arr); // ascending

		int nthLargest = arr[arr.length - n];

		System.out.println(nthLargest);

		int nthSmallest = arr[n - 1];

		System.out.println(nthSmallest);

	}
}
