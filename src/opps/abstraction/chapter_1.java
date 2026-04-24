package abstraction;

abstract class base3{
    public base3(){
        System.out.println("Base class constructor");
    }
    public void SayHello(){
        System.out.println("Hello");
}
    abstract public void greet();
}
class derived2 extends base3{
    @Override
    public void greet(){
        System.out.println("Hello, how are you?");
    }

    }



public class chapter_1 {
     public static void main(String[] args) {
        derived2 d = new derived2();
        d.SayHello();
        d.greet();

        
       
    }
}
