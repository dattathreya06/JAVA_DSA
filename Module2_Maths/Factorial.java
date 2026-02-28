package Module2_Maths;

import java.util.Scanner;

public class Factorial {

    public static int factorial(int num){
        int fact=1;

        for(int i=1;i<=num;i++){
            fact*=i;
        }
        return fact;

    }
     public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        System.out.print("Number of "+n+" is "+factorial(n));
        
    }
}
