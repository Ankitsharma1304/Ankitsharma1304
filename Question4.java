import java .util.Scanner;
public class Question4 {
    public static void main(String[] args) {
    /*Q1
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter marks of student");
      System.out.println("Marks of maths");
      int maths=sc.nextInt();
      System.out.println("Marks of science");
      int science=sc.nextInt();
      System.out.println("Marks of hindi");
      int hindi=sc.nextInt();
      int total=maths+science+hindi;
      System.out.println("total marks of 3 subject= " +total ); 
      int total_ave=total/3;
      System.out.println("total percentage ="+total_ave);
      if (total_ave>=40 && maths>=33&&science>=33&&hindi>=33) {
        System.out.println("pass");
        }else
        {
            System.out.println("fail");
        }
    */
    /*Q2 
      Scanner sc=new Scanner(System.in);
      System.out.println("Plese enter your salary");
      int salary=sc.nextInt();
      if (salary>=250000&&salary<=500000) {
        System.out.println("your tax is 5%");
      } else if (salary>=500000&&salary<=1000000) {
        System.out.println("your tax is 20%");
      } else if (salary>1000000) {
        System.out.println("your tax is 30%");
      } else {
        System.out.println("you don't need to pay tax"); 
      }
    */  
    /*Q3  
       
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number");
    int num =sc.nextInt();
    switch (num) {
        case 1:
            System.out.println("It is monday");
            break;
        case 2:
             System.out.println("Tuseday");
             break;
        case 3:
            System.out.println("It is Wednesday");
            break;
        case 4:
            System.out.println("It is thursday");
            break;
            case (5):
            System.out.println("It is friday");
            break;
        case 6:
            System.out.println("It is Saturday");
            break;
        case 7:
            System.out.println("It is Sunday");
            break;
        default:
        System.out.println("Invalid number ");
            break;
    }
    */
     /*Q4 
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the year");
    int year=sc.nextInt();
    if (year%4==0){
        System.out.println("it is a leap year");
    }else{
        System.out.println("it is not a leap year");
    } 
    */
    /*Q5 */
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your url");
    String URL=sc.nextLine();
        if (URL.endsWith(".com")) {
            System.out.println("It is a Commertial Website");
        }else if (URL.endsWith(".org")) {
            System.out.println("It is a oranization website ");
        }else if (URL.endsWith(".in")) {
            System.err.println("It is a indian website");            
        } else {
            System.out.println("invalide URl");
        }
            
        }
}
        


    

