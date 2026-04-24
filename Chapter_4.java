import java.util.Scanner;
public class Chapter_4 {

    public static void main(String[] args) {
    /*Q1
        Scanner sc=new Scanner(System.in);
        System.out.println(("Enter the number"));
        int n=sc.nextInt();
        for(int i=n;i<=100;i++){
           System.out.println(i*2);
        }
    */
    /*Q1 using while*/
    /* 
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int i=n;
        while(i<=100){
           System.out.println(2*i+1);
           i++;
        }
   */  
    /*Q1 using do while */
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n =sc.nextInt();
        int i=1;
           do{
        
            System.out.println(2*i);
            i++;
           } while(i<=n);
    }
    
}
