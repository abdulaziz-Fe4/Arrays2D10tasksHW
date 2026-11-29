import java.util.Scanner;

public class Task12 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("Enter 10 integers: ");
        for (int i = 0; i < 10; i++) {
            int num1 = sc.nextInt();
            if (num1 % 3 == 0) {
                count++;
            }
        }
        System.out.println();
        System.out.println("Count: " + count);
        System.out.println();
    }
}
