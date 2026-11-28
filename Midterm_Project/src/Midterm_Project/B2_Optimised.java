package Midterm_Project;
// O(N)  N = r * c

public class B2_Optimised {
	
	public static int forestPatches(int[][] map) {
	    if (map.length == 0) {
	        return 0;
	    }
	    int r = map.length;
	    int c = map[0].length;
	    int[] dr = {-1, 1, 0, 0};
	    int[] dc = {0, 0, -1, 1};

	    boolean[][] visited = new boolean[r][c];
	    int[] queue = new int[r * c];
	    int count = 0;

	    for (int i = 0; i < r; i++) {
	        for (int j = 0; j < c; j++) {
	            if (map[i][j] == 1 && !visited[i][j]) {
	                count++;

	                int head = 0;
	                int tail = 0;
	                queue[tail++] = i * c + j;
	                visited[i][j] = true;

	                while (head < tail) {
	                    int cur = queue[head++];
	                    int ci = cur / c;
	                    int cj = cur % c;

	                    for (int d = 0; d < 4; d++) {
	                        int ni = ci + dr[d];
	                        int nj = cj + dc[d];
	                        if (ni >= 0 && ni < r && nj >= 0 && nj < c && map[ni][nj] == 1 && !visited[ni][nj]) {
	                            visited[ni][nj] = true;
	                            queue[tail++] = ni * c + nj;
	                        }
	                    }
	                }
	            }
	        }
	    }
	    return count;
	}
	
	public static void main(String[] args) {
	    int[][] map = {
	        {1, 1, 0, 0, 1},
	        {1, 0, 0, 1, 1},
	        {0, 0, 1, 0, 0},
	        {1, 0, 1, 0, 1},
	        {1, 1, 0, 0, 1}
	    };
	    System.out.println(forestPatches(map));       
	}
}
