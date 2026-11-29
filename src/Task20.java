public class Task20 {
    public static void main(String[] args){
        int[][] num = {
                {1,2,3,9},
                {4,5,6,10},
                {21,8,9,11}
        };
        for(int i = 0; i < num.length; i++){
            int lar = num[i][0];
            for(int a =0; a < num[i].length; a++){
                System.out.print(num[i][a] + " ");
                if(num[i][a] > lar){
                    lar = num[i][a];
                }
            }
            System.out.println("== " + lar);
        }
    }
}
