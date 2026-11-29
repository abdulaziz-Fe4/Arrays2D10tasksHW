public class Task19 {
    public static void main(String[] args){
        int[][] num = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        for(int i = 0; i < num.length; i++){
            int sum = 0;
            for(int a =0; a < num[i].length; a++){
                System.out.print(num[i][a] + " ");
                sum+= num[i][a];
            }
            System.out.println("== "+"Sum: " + sum);
        }
    }
}
