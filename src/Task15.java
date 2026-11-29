public class Task15 {
    static void main(String[] args) {
        int[] num = {1,2,3,4,5};
        int total = 0;
        for(int i = 0; i < num.length; i++){
            System.out.print(num[i] + " ");
            total+=num[i];
        }
        System.out.println();
        System.out.println("Total: " + total);
        double average = (total/num.length);
        System.out.println("Average: " + average);
    }
}
