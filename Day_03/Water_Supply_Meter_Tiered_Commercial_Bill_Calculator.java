package Day_03;
import java.util.Scanner;
public class Water_Supply_Meter_Tiered_Commercial_Bill_Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int usage = scanner.nextInt();
        double usageCharge = 0;
        double total;

        if(usage>50){
            usageCharge+=20*15;
            usageCharge+=30*28;
            usageCharge+=(usage-50)*42;
            double levy=usageCharge*0.12;
            total=levy+usageCharge;
            System.out.println("Usage Charge: Rs "+usageCharge+"| Levy (12%): Rs "+levy+" | Total: Rs"+total);
        }
        else if(usage>20){
            usageCharge+=20*15;
            usageCharge+=(usage-20)*28;
            System.out.println("Usage Charge: Rs "+usageCharge+"| Levy/Rebate : Rs 0.00 | Total: Rs"+usageCharge);
        }
        else if(usage<15){
            usageCharge=usage*15;
            double rebate=100;
            total=usageCharge-rebate;
            System.out.println("Usage Charge: Rs "+usageCharge+"| Rebate : Rs 100.00 | Total: Rs"+total);

        }
        else{
            usageCharge+=usage*15;
            System.out.println("Usage Charge: Rs "+usageCharge+"| Levy/Rebate : Rs 0.00 | Total: Rs"+usageCharge);
        }
        scanner.close();

    }
}
