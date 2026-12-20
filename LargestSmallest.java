import java.util.Scanner;
public class LargestSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[6];
        System.out.println("Enter 6 numbers");
        for(int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();

        }
        int Largest = numbers[0];
        int Smallest = numbers[0];
        for(int i = 0; i< numbers.length; i++) {
            if(numbers[i] > Largest) {
                Largest = numbers[i];

            }
            if(numbers[i] < Smallest) {
                Smallest = numbers[i];

            }
            System.out.println("Largest =" + Largest);
            System.out.println("smallest =" + Smallest);
            sc.close();
        }
    }
}