
package Day_03;
import java.util.Scanner;

public class University_Ending_Score_and_Honors_Standing_Converter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double firstSub = sc.nextDouble();
        double secSub = sc.nextDouble();
        double thirdSub = sc.nextDouble();

        double per = (firstSub + secSub + thirdSub) / 3;
        double score = per / 10;

        if (firstSub >= 50 && secSub >= 50 && thirdSub >= 50 && score >= 8.5) {
            System.out.println("Percentage: " + per + "| Score: " + score + "/10" +"| Standing: First Division with Distinction");

        }
        else if (firstSub >= 40 && secSub >= 40 && thirdSub >= 40 && score >= 6.5) {
            System.out.println("Percentage: " + per +"| Score: " + score + "/10" +"| Standing: First Division");

        }
        else if (firstSub >= 40 && secSub >= 40 && thirdSub >= 40 && score >= 4.0) {
            System.out.println("Percentage: " + per +"| Score: " + score + "/10" + "| Standing: Pass");

        }
        else {
            System.out.println("Percentage: " + per + "| Score: " + score + "/10" + "| Standing: Fail");

        }

        sc.close();
    }
}
