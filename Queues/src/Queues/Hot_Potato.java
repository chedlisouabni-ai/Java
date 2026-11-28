package Queues;

import java.util.concurrent.LinkedBlockingQueue;

public class Hot_Potato {

	  public static int hotPotato(int n, int k) {
	        LinkedBlockingQueue q = new LinkedListQueue();
	        for (int i = 1; i <= n; i++) {
	            q.enqueue(i);
	        }

	        System.out.print("eliminated:");
	        while (q.size() > 1) {
	            for (int i = 1; i < k; i++) {
	                q.enqueue(q.dequeue());
	            }
	            System.out.print(" " + q.dequeue());
	        }

	        return q.dequeue();
	    }

	    public static void main(String[] args) {
	        int winner = hotPotato(7, 3);
	        System.out.println();
	        System.out.println("winner : " + winner); // attendu : eliminated: 3 6 2 7 5 1 puis winner : 4
	    }
	}
}
