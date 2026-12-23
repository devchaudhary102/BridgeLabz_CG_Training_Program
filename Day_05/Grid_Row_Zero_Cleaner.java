// Grid Row-Zero Cleaner (Without Chain Reaction)
// Scenario
// At GridLogic, a 3-by-3 status sheet ([[1,1,1],[1,0,1],[1,1,1]]) flags failed sectors using 0. Whenever a 0 appears, its entire row and entire column must turn to 0—careful not to turn the whole sheet into zeros accidentally while sweeping!
// First record which rows and columns hold an original 0, then apply the zeroing cleanly in a second pass.
// 1. Two-Pass Rule: Record zero rows and zero columns separately before overwriting.
// 2. Print: Display all 3 updated rows.
// Problem Requirement
// Zero out every row and column containing an original 0 inside a 3-by-3 grid without cascading.
// Sample Input


// Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
// Sample Output


// [1, 0, 1]
// [0, 0, 0]
// [1, 0, 1]



package Day_05;

public class Grid_Row_Zero_Cleaner {
        public static void main(String[] args) {
        int[][] grid = {{1, 1, 1},{1, 0, 1},{1, 1, 1}};
        boolean[] zeroRows = new boolean[grid.length];
        boolean[] zeroColumns = new boolean[grid[0].length];

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 0) {
                    zeroRows[row] = true;
                    zeroColumns[column] = true;
                }
            }
        }

        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (zeroRows[row] || zeroColumns[column]) {
                    grid[row][column] = 0;
                }
            }
        }

        for (int[] row : grid) {
            System.out.print("[");
            for (int column = 0; column < row.length; column++) {
                if (column > 0) {
                    System.out.print(", ");
                }
                System.out.print(row[column]);
            }
            System.out.println("]");
        }
    }
}


