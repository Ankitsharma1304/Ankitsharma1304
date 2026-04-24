package abstraction;

interface cycle {

    void start();
    void brak();    
    
}
class avoncycle implements cycle {
    public void start() {
        System.out.println("Avon cycle is started");

}
     public void brak() {
        System.out.println("Avon cycle is braked");

    }
}
public class intefaces {
    public static void main(String[] args) {
        avoncycle ac = new avoncycle();
        ac.start();
        ac.brak();
          
    }
}
