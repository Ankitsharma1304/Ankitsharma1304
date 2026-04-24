public class call_by_value { 
    public static int multiply(int a,int b){
         int product=a*b;
         return product;
    }
    public static int factorial(int n){
        int f=1;
        for (int i=1;i<=n;i++){
             f=f*i;
          
        } 
         return f;
    }
    public static int binomial_Coefficent(int n,int r){
        int a=factorial(n);
        int b=factorial(r);
        int c=factorial(n-r);
        int BC=a/(b*c);
        return BC;
    }

    public static void main(String[] args) {
        int prod=multiply(8,5);
        System.out.println((prod));
        int factorial=factorial(5);
        System.out.println(factorial);
        int binomial=binomial_Coefficent(5, 2);
        System.out.println(binomial);
        
        
    }
}
