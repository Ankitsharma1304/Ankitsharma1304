package Arrays;

public class Questin_5 {
    public static void main(String[] args) {
        int[] arr={1,12,21,32,43,455};
        int max=0;
        for(int e:arr){
            if(e>max){
                max = e;
            }
        }
        System.out.println("the value of the maximum elemant in this arry is : "+ max);
    }
    
}
