package Day_06;

public class Hollow_Symmetrical_Diamond_Star_Frame_Printer {
    public static void main(String[] args) {
        int halfHeight = 4;

        for (int row = 1; row <= halfHeight; row++) {
            printRow(row, halfHeight);
        }

        for (int row = halfHeight - 1; row >= 1; row--) {
            printRow(row, halfHeight);
        }
    }

    private static void printRow(int row, int halfHeight) {
        for (int space = 1; space < halfHeight - row + 1; space++) {
            System.out.print(" ");
        }

        int rowWidth = 2 * row - 1;
        for (int column = 1; column <= rowWidth; column++) {
            if (column == 1 || column == rowWidth) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
