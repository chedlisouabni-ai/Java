package Recursion;

//Lab - Recursion

public class RecursionExercises {

 // ===== Exercise 1: Sum of even numbers =====

 public static int sumEvenNumbers(int[] values) {
     // TODO
     return 0;
 }

 public static int sumEvenRecursive(int[] values, int index) {
     // TODO
     return 0;
 }

 public static int sumEvenRecursive(int[] values) {
     return sumEvenRecursive(values, 0);
 }

 // ===== Exercise 2: Digits of an integer =====

 public static int countOfDigits(int n) {
     if(n<10){
     	return 1;
     			}
     return countOfDigits(n/10)+1;
     
 }

 public static int sumOfDigits(int n) {
 	if(n<10){
     	return n;
     	
 }
 	return sumOfDigits(n/10)+n%10;
 	
 }
 // ===== Exercise 3: Is the array sorted? =====

 public static boolean isSorted(int[] a, int index) {
     if(a[index]>a[index+1]){
     	return false;
     }
      if(index ==a.length) {
     	 return true;
      }
     return isSorted(a,index+1);
 }

 public static boolean isSorted(int[] a) {
     return isSorted(a, 0);
 }

 // ===== Exercise 4: Number triangle =====

 public static void printRow(int n) {
 	if(n==0) {
 		return;
 	}
 	printRow(n);
 	
 }

 public static void numberTriangle(int n) {
 	if (n == 0) {
         return;
     }
     numberTriangle(n - 1);
     printRow(n);
     System.out.println();
 }

 // ===== Homework: The diamond =====

 public static void reverseTriangle(int n) {
     if (n == 0) {
         return;
     }
     printRow(n);
     System.out.println();
     reverseTriangle(n - 1);
 }
 
 public static void diamond(int n) {
 	numberTriangle(n);
     reverseTriangle(n - 1);
 }

 // ===== Tests (do not modify) =====

 static void testSumEven(int expected, int... values) {
     System.out.println("array = " + java.util.Arrays.toString(values));
     System.out.println("  iterative expected " + expected + " -> got " + sumEvenNumbers(values));
     System.out.println("  recursive expected " + expected + " -> got " + sumEvenRecursive(values));
 }

 static void testDigits(int n, int expectedCount, int expectedSum) {
     System.out.println("n = " + n);
     System.out.println("  countOfDigits expected " + expectedCount + " -> got " + countOfDigits(n));
     System.out.println("  sumOfDigits   expected " + expectedSum + " -> got " + sumOfDigits(n));
 }

 static void testSorted(boolean expected, int... values) {
     System.out.println("array = " + java.util.Arrays.toString(values));
     System.out.println("  isSorted expected " + expected + " -> got " + isSorted(values));
 }

 static void testTriangle(int n, String... expectedRows) {
     System.out.println("n = " + n);
     System.out.println("  expected:");
     for (String row : expectedRows) {
         System.out.println("    " + row);
     }
     System.out.println("  got:");
     numberTriangle(n);
 }

 static void testDiamond(int n, String... expectedRows) {
     System.out.println("n = " + n);
     System.out.println("  expected:");
     for (String row : expectedRows) {
         System.out.println("    " + row);
     }
     System.out.println("  got:");
     diamond(n);
 }

 public static void main(String[] args) {
     System.out.println("========== Exercise 1 - Sum of even numbers ==========");
     testSumEven(12, 1, 2, 3, 4, 6);
     testSumEven(0, 1, 3, 5);
     testSumEven(12, 2, 4, 6);
     testSumEven(-4, -6, 0, 2, 7);
     testSumEven(0);

     System.out.println("\n========== Exercise 2 - Digits ==========");
     testDigits(7, 1, 7);
     testDigits(10, 2, 1);
     testDigits(732, 3, 12);
     testDigits(3278, 4, 20);
     testDigits(1000000, 7, 1);

     System.out.println("\n========== Exercise 3 - Is the array sorted? ==========");
     testSorted(true);
     testSorted(true, 5);
     testSorted(true, 1, 3, 3, 8);
     testSorted(true, 4, 4, 4);
     testSorted(true, -3, -1, 0, 2);
     testSorted(false, 2, 5, 4, 9);
     testSorted(false, 5, 4, 3);
     testSorted(false, 2, 1);
     testSorted(false, 1, 2, 3, 2);

     System.out.println("\n========== Exercise 4 - Number triangle ==========");
     testTriangle(1, "1");
     testTriangle(3, "1", "12", "123");
     testTriangle(5, "1", "12", "123", "1234", "12345");

     System.out.println("\n========== Homework - The diamond ==========");
     testDiamond(1, "1");
     testDiamond(3, "1", "12", "123", "12", "1");
     testDiamond(5, "1", "12", "123", "1234", "12345", "1234", "123", "12", "1");
 }
}

