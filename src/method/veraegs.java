public class veraegs {
    static int sum(int...arr){
        int sum = 0;
        for (int i : arr) {
            sum += i;
    }return sum;}
    public static void main(String[] args) {
        System.out.println("the sum ="+ sum(2,5,5));
    
}
}