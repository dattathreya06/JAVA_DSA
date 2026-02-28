package Module1_Intro;
import java.util.Scanner;

public class SumOfEvenPositions {
        public static int sumOfEvenPositions(int arr[]) {
        int sum = 0;
        for (int i = 0; i < arr.length; i+=2) {
            sum += arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[sc.nextInt()];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
        System.out.print("Sum Of Even Positions " + sumOfEvenPositions(arr));

    }

    
    
}
