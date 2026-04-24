package access_modifier;
class Radius{
    private int r;
    private  int h;
    public  Radius(int radius,int hight){
        this.r = radius;
        this.h = hight;
    }
      public void setRadius(int radius) {
        this. r = radius;
    }
    public double getradius()
    {
        return r;
    }
    public void setHight(int hight) {
        this. h= hight;
    }
    public int gethight(){
        return h;
    }
    public double area(){
        return 3.14*r*r+h*2*3.14*r;
    }
    public double volume(){
        return 3.14*r*r*h;
    }
}
class rectangle
{
   private int L;
   private int B;
   public rectangle()
   {
    this.L = 25;
    this.B = 25;
   }
   public rectangle(int length,int bredth){
    this.L = length;
    this.B = bredth;

   }
   public int getlength(){
    return L;
   }
   public int getbredth(){
    return B;
   }
        
}  
class sphere{
    private int r;
    public sphere(int radius){
        this.r = radius;
}
    public int getradius()
    {
        return r;
    }
    public double area1(){
        return 4*3.14*r*r;
    }
    public double volume1(){
        return 4/3*3.14*r*r*r;
    }
}
   


public class cylinder {
    public static void main(String[] args) {
        /* 
        Radius r =new Radius( 12,25 );
        //problume1
      /// r.setRadius(5);
        System.out.println("the radius = "+ r.getradius());
       // r.setHight(550);
        System.out.println("the hight = " + r.gethight());
        ///problume2
        System.out.println("the area of cylinder = "+r.area());
        //problume3
        System.out.println("the volume of cylinder = "+r.volume() );
    */ 
         //problume4
        /*  rectangle r = new rectangle();
         System.out.println("the length of rectangle = "+r.getlength());
         System.out.println("the bredth of rectangle = "+r.getbredth());
         rectangle r1 = new rectangle(12,24);
         System.out.println("the length of rectangle = "+r1.getlength());
         System.out.println("the bredth of rectangle = "+r1.getbredth());
         */
        //problume5
        sphere s = new sphere(5);
        System.out.println("the radius of sphere = "+s.getradius());
        System.out.println("the area of sphere = "+s.area1());
        System.out.println("the volume of sphere = "+s.volume1());
            
       }  
}
