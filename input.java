import java.util.Scanner;
public class input {
 public static void main(String[] args) {
    System.out.println("taking input from the user");
    Scanner r = new Scanner(System.in);
    System.out.println("enter number 1");
    int a=r.nextInt();
    System.out.println("enter number 2");
    int b=r.nextInt();
    int sum=a+b;
    System.out.println(sum);

    
 }   
}
