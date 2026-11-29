import java.util.Scanner;

public class Task13 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = {1,2,3,4,5,6,7,8};
        System.out.print("Your value: ");
        int val = sc.nextInt();
        int index = -1;
        for(int i = 0; i < num.length; i++){
            if(val==num[i]){
                index = i;
                break;
            }

        }
        if (index != -1) {
            System.out.println("Index: " + index);
        } else {
            System.out.println("Not found");
        }
        System.out.println();
    }
}
