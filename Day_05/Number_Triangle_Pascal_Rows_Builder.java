package Day_05;

public class Number_Triangle_Pascal_Rows_Builder {
    public static void main(String[] args) {
        int nRows= 5;
        int[] pRow = {1};

        for(int r = 1; r <= nRows; r++) {
            int[] curRow = new int[r];
            curRow[0] = 1;
            curRow[r - 1] = 1;

            for(int c = 1; c < r - 1; c++) {
                curRow[c] = pRow[c - 1] + pRow[c];
            }

            for(int c = 0; c < curRow.length; c++) {
                if (c> 0) {
                    System.out.print(" ");
                }
                System.out.print(curRow[c]);
            }
            System.out.println();
            pRow = curRow;
        }
    }
}