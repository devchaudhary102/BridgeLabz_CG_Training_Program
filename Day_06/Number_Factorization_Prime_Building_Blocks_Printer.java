package Day_06;

import java.util.ArrayList;
import java.util.List;

public class Number_Factorization_Prime_Building_Blocks_Printer {
    public static void main(String[] args) {
        int number = 360;
        int remaining = number;
        List<Integer> primeFactors = new ArrayList<>();

        for (int divisor = 2; divisor <= remaining / divisor; divisor++) {
            while (remaining % divisor == 0) {
                primeFactors.add(divisor);
                remaining /= divisor;
            }
        }

        if (remaining > 1) {
            primeFactors.add(remaining);
        }

        System.out.println("Prime Factors of " + number + ": " + primeFactors);
    }
}
