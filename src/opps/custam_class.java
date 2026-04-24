
class Employee{
    int id;
    String name;
    public void printDetalis(){
        System.out.println("Employee id: "+id);
        System.out.println("Employee name: "+name);
    }
}
public class custam_class {
    public static void main(String[] args) {
    System.out.println("this is our custom class");
    Employee harry =new Employee();
    Employee jone = new Employee();
    harry.id = 1;
    harry.name = "ankit sharma";
    jone.id = 12;
    jone.name = "anjali sharma";
    harry.printDetalis();
    jone.printDetalis();
 }
}