package Day_02;

import java.util.Scanner;

public class Warehouse_Four_Corner_Overlap_Rectangle_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();

        double overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        double overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        if (overlapWidth > 0 && overlapHeight > 0) {
            double area = overlapWidth * overlapHeight;
            System.out.print("Zones Overlap: Yes | Overlap Area: ");

            if (area == Math.floor(area)) {
                System.out.println((long) area + " sq.m");
            } else {
                System.out.println(area + " sq.m");
            }
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}