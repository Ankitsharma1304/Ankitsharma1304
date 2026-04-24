public class patter { 
    public static void main(String[] args) {
        /* Q1
    
         int n=4;
         for(int i=1;i<=n;i++)
         {
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
         }
        */
        /*Q2 
        int n=4;
        for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("*");
            }System.out.println();
        }
        */
        /*Q3 
        int n=4;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        */
        /*Q4 */
        int n=4;
        char h='A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(h);
                h++;
            }System.out.println();
        }

    }
    
}
