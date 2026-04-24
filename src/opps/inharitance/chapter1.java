package inharitance;
class base{
    int x;
    public void setx(int x){
          this.x=x;
    }
    public int getx(){
        return x;
    }
    public void print_me(){
        System.out.println("Base class");
    }
}
class derived extends base{
    int y;
    public void sety(int y){
        this.y=y;
    }
    public int gety(){
        return y;
    }
}

public class chapter1 {
    public static void main(String[] args) {
        // creating the base class object
        /*base b=new base();
        b.setx(10);
        System.out.println(b.getx());
        b.print_me();*/
        
        derived dr=new derived();
        dr.sety(20);
        System.out.println(dr.gety());
        dr.setx(10);
        System.out.println(dr.getx());
        dr.print_me();


    
}
}
