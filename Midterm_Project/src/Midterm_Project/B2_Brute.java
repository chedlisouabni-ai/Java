package Midterm_Project;
// O(N**2)  N = r * c

public class B2_Brute {
	
	public static int forestPatchesBrute(int[][] map) {
	    if (map.length == 0) {
	        return 0;
	    }
	    int r = map.length;
	    int c = map[0].length;
	    int[] dr = {-1, 1, 0, 0};
	    int[] dc = {0, 0, -1, 1};

	    int[][] label = new int[r][c];
	    for (int i = 0; i < r; i++) {
	        for (int j = 0; j < c; j++) {
	            if (map[i][j] == 1) {
	                label[i][j] = i * c + j;
	            } else {
	                label[i][j] = -1;
	            }
	        }
	    }

	    boolean changed = true;
	    while (changed) {
	        changed = false;
	        for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
	                if (map[i][j] == 0) {
	                    continue;
	                }
	                for (int d = 0; d < 4; d++) {
	                    int ni = i + dr[d];
	                    int nj = j + dc[d];
	                    if (ni >= 0 && ni < r && nj >= 0 && nj < c && map[ni][nj] == 1 && label[ni][nj] < label[i][j]) {
	                        label[i][j] = label[ni][nj];
	                        changed = true;
	                    }
	                }
	            }
	        }
	    }

	    int count = 0;
	    for (int i = 0; i < r; i++) {
	        for (int j = 0; j < c; j++) {
	            if (map[i][j] == 1 && label[i][j] == i * c + j) {
	                count++;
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
	    System.out.println(forestPatchesBrute(map));
	}

}
