package Arrays;

public class Question_3 {
    public static void main(String[] args) {
        int [][] met1={{1,2,3},
                       {4,5,6}};
        int [][] met2={{2,6,13},
                       {3,7,1}} ;
        int [][] res={{0,0,0},
                      {0,0,0}} ;
        for(int i=0;i<met1.length;i++){
            for(int j=0;j<met1[i].length;j++){
                res[i][j]=met1[i][j]+met2[i][j];
                System.out.print(res[i][j] +" ");
            }
            System.out.println();
         }

        }
                                                   
    }
    
    

 