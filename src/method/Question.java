class janf{
     static void multiplecation(int n){
      for(int i=1;i<=10;i++){
        System.out.format(" %d X %d = %d \n ",n ,i,n*i);
      }
    }
     static int sumrec(int n){
      if(n==0){
        return 1;
      }
      else{
        return n+sumrec(n-1);
      }
     }
     static void pattern1(int n){
      for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
          System.out.print("*");
     }
     System.out.println();
    }
    }
    static void pattern2(int n){
      for(int i=0;i<=n;i++){
        for(int j=n;j>=i;j--){
          System.out.print("*");
    }
         System.out.println();
  }
  }
    static int fib(int n){
      if(n==0 || n==1){
        return n;
    }else{
      return fib(n-1)+fib(n-2);
    }
  }
    static int avg(int...arr){
      int sum=0;
      for(int i:arr){
          sum+=i;

      } return sum / arr.length;
    }
    

    public static void main(String[] args) {
           //problum 1
           //multiplecation(5);
           //problume2
           // pattern1(4);
           //problume 3
           //System.out.println(sumrec(5));
           //problum 4
           //pattern2(3);
           //problume 5
           //System.out.println(fib(2));
           //problume 5
           System.err.println("The average ="+avg(52,52,6,24,20));
           



    }
}
