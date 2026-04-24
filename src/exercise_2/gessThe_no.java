package exercise_2;
import java .util.Random;
import java.util.Scanner;
class game1{
    public int number;
    public int guess;
    public int noofgesses =0; 

    public int getnoofgesses(){
        return noofgesses;
    }
    public void setnoofgusses(int noofgesses ){
        this.noofgesses = noofgesses ;
    }
       game1(){
        Random rand = new Random();
        this.number=rand.nextInt(100);
        
    }
    void takeuserinput1(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Guess the number");
        this.guess = sc.nextInt();

    }
    boolean iscorrectNumber3(){
        noofgesses++;
        if(guess==number){
            System.out.format("You guessed the number the number is %d, you gessed in %d time\n",number,noofgesses);
            return true ;
        }
        else if (guess<number) {
            System.out.println("the number is to less");
        }
        else if(guess>number){
            System.out.println("the number is to high");
        }
        

                    return false;
                   
        
    }
}


public class gessThe_no {
    public static void main(String[] args) {
        game1 g1 = new game1();
        boolean B=false;
        while (!B) {
            g1.takeuserinput1();
            B = g1.iscorrectNumber3();
            
           
         }
            
        }
       

        

    
}
