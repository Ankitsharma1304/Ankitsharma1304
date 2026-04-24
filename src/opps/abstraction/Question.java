package abstraction;

 abstract class pen{
    abstract void write();
    abstract void refill();
}
class ballpen extends pen{
    public void write(){
        System.out.println("Writing with ball pen");
    }
    public void refill(){
        System.out.println("Refilling ball pen");
    } 
    public void changenib(){
        System.out.println("Changing the nib of ball pen");
    }
}
 class monkey {
    public void jump(){
        System.out.println("Monkey is jumping");
      }
      public void bite(){
        System.out.println("Monkey is biting");
        }
}
 interface BasicAnimal{
        void eat();
        void sleep();
}
 class Human extends monkey implements BasicAnimal{
    public void eat(){
        System.out.println("Human is eating");
        }
        public void sleep(){
            System.out.println("Human is sleeping");
            }
 }
 
public class Question {
    public static void main(String[] args) {
       /*  ballpen bp = new ballpen();
        bp.write();
        bp.refill();
        bp.changenib();
        Human h = new Human();
        h.eat();
        h.sleep();
        h.jump();
        h.bite();*/
       
    }
       
    
    
 }

    
    

