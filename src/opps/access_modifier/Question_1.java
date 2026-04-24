package access_modifier;



class Employee1 {
int salary;
String name;
public int getsalary(){
    return salary;
}
public String getName(){
    return name;

}
public void setName(String n){
    name = n ;
}
}
class cellphone{
    public void ringing(){
        System.out.println("ringing");
    }
    public void vibrating()
    {
        System.out.println("vibrating");

    }

}
class rectangle{
    int length;
    int breadth;
    public void initialize(int l,int b){
        length=l;
        breadth=b;
   }
    public int area(){
        return length*breadth;
    
    }
    public int perimeter(){
        return 2*(length+breadth);
    }
}
class square{
    int side;
    public void initialize(int s){
        side=s;
    }
    public int area(){
        return side*side;
    
    }
    public int perimeter(){
        return 4*side;
    }

}
class TommyVercitti{
    public void run(){
        System.out.println("running");
    }
    public void firing(){
        System.out.println("firing");
    }
    public void hit(){
        System.out.println("hit");
    }
}
class circle{
    float R;
    public void initialize(float r){
        R=r;
    }
    public float area(){
        return ( 22/7)*R;
    
    }
    
}

public class Question_1 {
      public static void main(String[] args) {
        //Question 1
    /*
    Employee1 harry = new Employee1();
    harry.setName("Harry");
    harry.salary=233;
    System.out.println(harry.getsalary());
    System.out.println(harry.getName());
*/
       //Question 2
    /*cellphone ankit = new cellphone();
    ankit.ringing();
    ankit.vibrating();
*/   
        //Question 3
    /*rectangle rec=new rectangle();
    rec.initialize(25 , 23);
    System.out.println("the area ="+ rec.area());
    System.out.println("the perimeter= "+ rec.perimeter());
   */
        // Question 4
    /*square sq=new square();
    sq.initialize(52);
    System.out.println("the area = "+sq.area());
    System.out.println("the perimeter = "+sq.pereimeter());
    */
        // Question 5
    /*TommyVercitti tv=new TommyVercitti();
    tv.run();
    tv.firing();
    tv.hit();
    */
        // Question 6
    circle cr=new circle();
    cr.initialize(7);
    System.out.println("the area of circle is "+cr.area());
    
}
}