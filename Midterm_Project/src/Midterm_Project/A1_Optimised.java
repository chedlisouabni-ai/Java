package Midterm_Project;
//O(1)

public class A1_Optimised {

    public static int teaUrn(int[] orders) {
        int total = orders[0] + orders[1] + orders[2];
        int biggest = Math.max(orders[0], Math.max(orders[1], orders[2]));
        int byTaps = (total + 1) / 2;
        return Math.max(biggest, byTaps);
    }

    public static void main(String[] args) {
        int[] orders = {3, 5, 1};
        System.out.println(teaUrn(orders));
    }

}
