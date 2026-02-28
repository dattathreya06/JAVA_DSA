package Module2_Maths;

import java.util.Scanner;

public class CountNumberOfDigits {

    public static int countDigits(int num){
        int count=0;

        while(num!=0){
            num=num/10;
            count++;
        }

        return count;
    }


    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        System.out.print("Number of digits "+n+" is "+countDigits(n));
        
    }

    
    
}
