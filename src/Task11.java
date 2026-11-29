public class Task11 {
    public static void main(String[] args){
        int[] num = {1,2,3,4,5,6,7,8};
        int sum = 0;
        for(int i = 1; i < num.length; i++) {
            System.out.print(num[i] + " ");
            sum+=num[i];
            i++;

        }
        System.out.println();
        System.out.println("Sum: " + sum);
        System.out.println();
    }
}
