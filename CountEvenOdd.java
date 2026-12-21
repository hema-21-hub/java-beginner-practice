import java.util.Scanner;
public class CountEvenOdd {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] numbers = new int[5];
    int evenCount = 0;
    int oddCount = 0;
    System.out.println("Enter 5 numbers:");
    for (int i = 0; i < numbers.length; i++) {
        numbers[i] = sc.nextInt();
        if (numbers[i] % 2 == 0) {evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even Numbers Count = " + evenCount);
        System.out.println("Odd Numbers Count = " + oddCount);

        sc.close();
    }
}