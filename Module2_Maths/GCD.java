package Module2_Maths;

import java.util.Scanner;

public class GCD {

    public static int findGCD(int n,int m){
      

        while(n !=0){
            int rem=m%n;
                m=n;
                n=rem;
            

        }
        return m;

    }
    

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int n=sc.nextInt();
         int m=sc.nextInt();
         sc.close();
         System.out.println("GCD of "+n+" and "+m+" is "+findGCD(n,m));
    }
}
