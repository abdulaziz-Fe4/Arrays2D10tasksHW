import java.util.Scanner;

public class Task18 {
    public static void main(String[] args){
        int[][] num = {
                {1,2,3,4,5,6},
                {1,2,3,4,5,0}
        };
        int count = 0;
        for(int i = 0; i< num.length; i++){
            for(int a = 0; a < num[i].length; a++){
                System.out.print(num[i][a] + " ");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < 6; i++) {
            if (num[0][i] == num[1][i]) {
                count++;
            }
        }

        System.out.println("Matches: " + count);
    }
}
