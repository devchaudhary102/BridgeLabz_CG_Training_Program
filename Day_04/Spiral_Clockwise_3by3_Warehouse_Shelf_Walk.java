package Day_04;

import java.util.ArrayList;
import java.util.List;

public class Spiral_Clockwise_3by3_Warehouse_Shelf_Walk {

    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3},{4, 5, 6},{7, 8, 9}};

        List<Integer> spiralOrder = new ArrayList<>();
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                spiralOrder.add(grid[top][col]);
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                spiralOrder.add(grid[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiralOrder.add(grid[bottom][col]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiralOrder.add(grid[row][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: "+spiralOrder);
    }
}