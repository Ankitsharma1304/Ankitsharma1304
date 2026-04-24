package inharitance;
class base1{

    public base1(){
        System.out.println("i am the base class constructore");

    }
    
    public base1(int x){
        System.out.println("i am the overloaded constructore with value of as :"+ x);
    }
}
class derived1 extends base1{
    public derived1(){
       // super(0);
        System.out.println("i am the derived class constructor");
    }
    derived1(int x,int y){
        super(x);

        System.out.println("i am the derived class overloaded constructor with a value of y as:"+y);
    }


}
class childderived extends derived1{
    public childderived(){
        System.out.println("i am a chid of derive constructor");
    }
    childderived(int x,int y,int z){
        super(x,y);
        System.out.println("i am a chid of derive overloaded constructor with a value of z a :"+z);
    } 


}


public class constructors_inharitance {
    public static void main(String[] args) {
        //derived1 d1=new derived1();
        //derived1 d=new derived1(4,5);
       // childderived c=new childderived(4,5,6);
        childderived c1=new childderived();

    }
    
}
