import java.util.Scanner;

public class Task14 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = {1,2,3,4,5,6,7,8};
        System.out.print("Enter limit: ");
        int limit = sc.nextInt();
        for (int i = 0; i < 7; i++) {
            if (num[i] > limit) {
                num[i] = limit;
            }
        }
        for (int i = 0; i < 7; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
    }
}
