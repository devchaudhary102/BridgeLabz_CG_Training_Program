package Day_03;
import java.util.Scanner;

public class Train_Arrival_24_Hour_Time_Addition_With_Day_Wrap {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String dep = sc.nextLine().trim();

        String[] parts = dep.split(":");
        int duration=sc.nextInt();
        int hour=Integer.parseInt(parts[0]);
        int min=Integer.parseInt(parts[1]);
        int total=(hour*60)+min+duration;
        int days=total/1440;
        int remainMin=total%1440;
        int hour1=remainMin/60;
        int remainMin2=remainMin%60;
        System.out.println("Arrival Time: "+hour1+":"+remainMin2+"(+"+days+"day)");
    
    }
}
