package Arrays;

public class Question_0 {
    public static void main(String[] args) {
         float[] number=new float[5];
         float sum=0f;
         number[0]=12.0f;
         number[1]=25.2f;
         number[3]=54.2f;
         number[4]=52.4f;
         number[2]=52.5f;
         for(int i=0;i<number.length;i++){
             sum = sum+number[i];
         }
         System.out.println(sum);
        




    }
    
}
