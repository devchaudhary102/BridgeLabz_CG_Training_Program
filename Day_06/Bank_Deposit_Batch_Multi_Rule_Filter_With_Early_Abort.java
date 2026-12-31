package Day_06;

public class Bank_Deposit_Batch_Multi_Rule_Filter_With_Early_Abort {
    public static void main(String[] args) {
        int[] deposits = {500, 0, 1200, 99999, 300};
        int auditedTotal = 0;

        for (int deposit : deposits) {
            if (deposit == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (deposit == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            System.out.println("Counted slip: Rs " + deposit);
            auditedTotal += deposit;
        }

        System.out.println("Audited Valid Total: Rs " + auditedTotal);
    }
}
