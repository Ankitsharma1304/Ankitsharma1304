package inharitance;
 class circle{
    public int radius;
      circle(int r){
        radius=r;
    }
    public double area(){
        return Math.PI* this.radius * this.radius;
    }


    
}
 class cylinder extends circle  {
   
    public int height;
    cylinder(int r,int h){
        super(r);
       this.height=h;
    }
    public double volume(){
        return Math.PI * this.radius * this.radius * this.height;
    }

    
}
/*class Rectangle{
    public int length;
    public int breadth;
    Rectangle(){
        System.out.println("i am a non pera construter of rectangle class");
    }
    Rectangle(int l,int b){
        System.out.println("I am a parameterized constructor of rectangle class");
        this.length=l;
        this.breadth=b;
    }
    public int area(){
        return length*breadth;
    }
}

class cuboid extends Rectangle{
    public int height;
    cuboid(){
        
        System.out.println("i am a non parameterized constructor of cuboid class");
    }
    cuboid(int l,int b,int h){
        super(l,b);
        System.out.println("i am a parameterized constructor of cuboid class");
        this.height=h;
      
    }
    public int volume(){
        return this.height*  this.length * this.breadth ;
    }


}*/
class rectangle{
    public int length;
    public int breadth;
    
    public void setlength(int l){
        this.length=l;
    }
    public void setbreadth(int b){
        this.breadth=b;
    }
    public int area1(){
        return length*breadth;
    }
}
class cuboid1 extends rectangle{
    public int height;
    public void sethight(int h){
        this.height=h;
    }
    public int sethight(){
        return this.height* this.length * this.breadth ;
    }
}



public class Question {
    public static void main(String[] args) {
        //problem 1 
      /*cylinder c = new cylinder(25,5);
        System.out.println(c.area());
        System.out.println(c.volume());
       */
       //problem 2
       /* cuboid cu=new cuboid(20,24,52);
         System.out.println(cu.area());
         System.out.println(cu.volume());
        */
        //problem 3
        cuboid1 cu=new cuboid1();
        cu.setlength(20);
        cu.setbreadth(24);
        cu.sethight(52);
        System.out.println(cu.area1());
        System.out.println(cu.sethight());
    
        



    }
    

}
