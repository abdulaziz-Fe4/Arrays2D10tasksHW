public class Task17 {
    public static void main(String[] args){
        int[] num = {1,2,3,4,5,6};
        for(int i = 1; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
        for(int i = 1; i < num.length; i++) {
            System.out.print((2 *num[i]) + " ");
        }
    }
}
