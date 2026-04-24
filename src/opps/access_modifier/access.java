package access_modifier;
    class Employees{
    private int id;
    private String name;

    public void setName(String n){
        name=n;
    }
    public String getName(){
        return name;
    }
    public void setid(int a){
        id=a;
    }
      public int getid(){
        return id;
      }


}
public class access {
    public static void main(String[] args) {
        Employees emp=new Employees();
        emp.setid(1);
        emp.setName("Rahul");
        System.out.println(emp.getName());
        System.out.println(emp.getid());

    }
    
}
