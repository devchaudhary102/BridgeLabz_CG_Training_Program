package Day_03;

import java.util.Scanner;

public class Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pCode = sc.nextInt();

        String view="No";
        String edit="No";
        String delete="No";
        if((pCode & 1) != 0){
            view="Yes";
        }
        if((pCode & 2)!=0){
            edit="Yes";
        }
        if((pCode & 4)!=0){
            delete="Yes";
        }

        System.out.println("Code "+pCode+" -> View: "+view+" | Edit: "+edit+" | Delete: "+delete);
        sc.close();
    }
}
