package Day_04;

public class Spiral_Clockwise_3by3_Warehouse_Shelf_Walk {

    public static void main(String[] args) {
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        int[] spiralOrder = new int[grid.length * grid[0].length];
        int count = 0;
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                spiralOrder[count++] = grid[top][col];
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                spiralOrder[count++] = grid[row][right];
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiralOrder[count++] = grid[bottom][col];
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiralOrder[count++] = grid[row][left];
                }
                left++;
            }
        }

        System.out.print("Spiral Order: [");
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(spiralOrder[i]);
        }
        System.out.println("]");
    }
}