package Midterm_Project;
//O(N)

public class A1_Brute {

	public static void main(String[] args) {
        int[] orders = {3, 5, 1};
        System.out.println(teaUrnBrute(orders));
    }
	
	public static int teaUrnBrute(int[] orders) {
	    int[] left = new int[3];
	    System.arraycopy(orders, 0, left, 0, 3);
	    int minutes = 0;

	    while (left[0] > 0 || left[1] > 0 || left[2] > 0) {
	        int first = 0;
	        for (int i = 1; i < 3; i++) {
	            if (left[i] > left[first]) {
	                first = i;
	            }
	        }

	        int second = -1;
	        for (int i = 0; i < 3; i++) {
	            if (i != first && (second == -1 || left[i] > left[second])) {
	                second = i;
	            }
	        }

	        left[first]--;
	        if (left[second] > 0) {
	            left[second]--;
	        }
	        minutes++;
	    }
	    return minutes;
	}
	
}