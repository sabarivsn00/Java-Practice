package Program_practice;

import java.util.LinkedHashSet;
import java.util.Set;

public class TomorrowTest {
	public static void main(String[] args) {
//		11.count the small letter,capital letter,number,special character
//		string s = "welcome to Java_ Word@234"
//		
//		String s = "welcome to Java_ Word@234";
//
//		int small = 0, capital = 0, number = 0, special = 0;
//
//		for (int i = 0; i < s.length(); i++) {
//			char ch = s.charAt(i);
//			if (ch >= 'a' && ch <= 'z') {
//				small++;
//			} else if (ch >= 'A' && ch <= 'Z') {
//				capital++;
//			} else if (ch >= '0' && ch <= '9') {
//				number++;
//			} else if (ch != ' ') { // ignore space as special character
//				special++;
//			}
//		}
//
//		System.out.println("Small letters: " + small);
//		System.out.println("Capital letters: " + capital);
//		System.out.println("Numbers: " + number);
//		System.out.println("Special characters: " + special);

//		10.sum of given number
//		int i = 12345;

//		int i = 12345;
//		int A, B = 0;
//
//		while (i > 0) {
//			A = i % 10; // get the last digit
//			B += A; // add it to sum
//			i = i / 10; // remove the last digit
//		}
//
//		System.out.println("Sum of digits: " + B);

//		9.Array Assending order
//
//		int[] arr = { 25, 35, 45, 15, 5 };
//		int Ass = 0;
//
//		for (int i = 0; i < arr.length; i++) {
//			for (int j = i + 1; j < arr.length; j++) {
//				if (arr[i] < arr[j]) {
//					Ass = arr[i];
//					arr[i] = arr[j];
//					arr[j] = Ass;
//
//				}
//			}
//			System.out.println(arr[i]);
//
//		8.Traiangle program (left side triangle)
//
//		int rows = 5;
//
//		for (int i = 1; i <= rows; i++) {
//			// Print stars for each row
//			for (int j = 1; j <= i; j++) {
//				System.out.print("*");
//			}
//			// Move to next line after each row
//			System.out.println();
//
//		7.Count Odd & Even in a given string
//		string s = "Welcome to Java";
//
//		String s = "Welcome to Java";
//		String Spl = s.replace(" ", "");
//		String[] Sp = s.split(" ");
//		int oddCount = 0, evenCount = 0;
//
//		for (int i = 0; i < Sp.length; i++) {
//			if ((i + 1) % 2 == 0) {
//				evenCount++;
//			} else {
//				oddCount++;
//			}
//		}
//
//		System.out.println("Total characters: " + s.length());
//		System.out.println("Odd position Word: " + oddCount);
//		System.out.println("Even position : " + evenCount);
//	}
//		6.Remove duplicate in a given string
//		string s = "Welcome to Java";
//
		String s = "Welcome to Java";
		String result = "";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (result.indexOf(ch) == -1) {
				result += ch;
			}
		}
		System.out.println("After removing duplicates: " + result);

//		5.Remove duplicate in a given integer
//	
//		int i = 1,1,2,2,3,3,4,4;
//
		int arr[] = { 1, 1, 2, 2, 3, 3, 4, 4 };
//		for (int i = 0; i < arr.length; i++) {
//			for (int j = i + 1; j < arr.length; j++) {
//				if (arr[i] == arr[j]) {
//					System.out.print(arr[i]);
//				}
//			}}

		Set<Integer> set = new LinkedHashSet<>();
		for (int num : arr) {
			set.add(num);
		}
		System.out.println("After removing duplicates: " + set);

//		int num = 265;
//
//		int rev = 0;
//		int temp = 0;
//
//		while (num != 0) {
//			temp = num % 10; // Get last digit
//			rev = rev * 10 + temp; // Add it to reverse number
//			num = num / 10; // Remove last digit
//		}
//
//		System.out.println("Reversed number: " + rev);
//
//		if (temp == rev) {
//			System.out.println("The given number is a palindrome.");
//		} else {
//			System.out.println("The given number is not a palindrome.");
//		}
//
//		String str = "sabari";
//
//		String rev = ""; // To store reversed string
//
//		// Reverse the string
//		for (int i = str.length() - 1; i >= 0; i--) {
//			rev = rev + str.charAt(i);
//
//		}
//		System.out.println(rev);
//
//		// Compare original and reversed strings (ignoring case)
//		if (str.equalsIgnoreCase(rev)) {
//			System.out.println("The string is a Palindrome.");
//		} else {
//			System.out.println("The string is NOT a Palindrome.");
//
//		}
	}
}
