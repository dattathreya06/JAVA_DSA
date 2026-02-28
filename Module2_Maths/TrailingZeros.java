package Module2_Maths;

import java.util.Scanner;

public class TrailingZeros {
    /*Trailing zeros means in 5!=120
     number of trailing zero continuous ending with zeros is 1 like wise..*/

     public static int trailingZeros(int n){
        int res=0;
      

        while(n != 0){
            n=n/5;   //calculating number of 5s in the given number and adding it to the res
            res+=n;
        }
        return res;
     }
     

     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         sc.close();
         System.out.println("Number of Trailing Zeros in "+n+" is/are: "+trailingZeros(n));

     }
}
