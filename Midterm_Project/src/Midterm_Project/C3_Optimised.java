package Midterm_Project;
import java.util.Arrays;
// O(N)

public class C3_Optimised {

	public static int[] rollingPeak(int[] readings, int k) {
	    int n = readings.length;
	    int[] result = new int[n - k + 1];
	    int[] dq = new int[n];
	    int head = 0;
	    int tail = 0;

	    for (int i = 0; i < n; i++) {
	        if (head < tail && dq[head] <= i - k) {
	            head++;
	        }

	        while (head < tail && readings[dq[tail - 1]] <= readings[i]) {
	            tail--;
	        }

	        dq[tail++] = i;

	        if (i >= k - 1) {
	            result[i - k + 1] = readings[dq[head]];
	        }
	    }
	    return result;
	}
	
	public static void main(String[] args) {
	    int[] readings = {2, 7, 3, 1, 5, 4, 6, 2};
	    int k = 3;
	    System.out.println(Arrays.toString(rollingPeak(readings, k)));
	}
}
