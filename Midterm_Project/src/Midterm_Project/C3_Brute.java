package Midterm_Project;
import java.util.Arrays;
// O(N**2)

public class C3_Brute {

	public static int[] rollingPeakBrute(int[] readings, int k) {
	    int n = readings.length;
	    int[] result = new int[n - k + 1];

	    for (int i = 0; i <= n - k; i++) {
	        int max = readings[i];
	        for (int j = i + 1; j < i + k; j++) {
	            if (readings[j] > max) {
	                max = readings[j];
	            }
	        }
	        result[i] = max;
	    }
	    return result;
	}
	
	public static void main(String[] args) {
	    int[] readings = {2, 7, 3, 1, 5, 4, 6, 2};
	    int k = 3;
	    System.out.println(Arrays.toString(rollingPeakBrute(readings, k))); 
	}
}
