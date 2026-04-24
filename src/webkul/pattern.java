import java.util.Scanner;
public class pattern {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n%2==0) {
            System.out.println("Enter odd Number");
        } 
        else {
            for(int i=0;i<=0;i++){
                for(int j=0;j<n;j++){
                    System.out.print(" ");
            }
            for(int k =0;k<n;k++){
                System.out.print("*");
            }
            System.out.println();
        }    
        //second part
        for(int i=0;i<n;i++){
            for(int j=0;j<=((n/2)+n);j++){
                if(j==((n/2)+n)){
                System.out.print("e");
                }
                else{
                    System.out.print(" ");
                }
    
           }
        System.out.println();
    }
      //third part
      for(int i=0;i<=0;i++){
        for(int j=0;j<n;j++){
            System.out.print("e");
    }
}

    for(int k=0;k<=0;k++){
        for(int j=0;j<n;j++){
            System.out.print("*");
    }
}

    for(int l=0;l<=0;l++){
        for(int j=0;j<n;j++){
            System.out.print("e");
    }
}
    System.out.println();
     
    for(int i=0;i<n/2;i++){
        for(int j=0;j<n+1+i;j++){
            System.out.print(" ");
        }
        for(int j=0;j<=n/2;j++){
            System.out.print("*");
        }
        System.out.println();
        }
        
    }
     
    

      }
   }



    
    
