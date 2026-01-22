import  java.util.Scanner;

public class fibbonaci {

    static int fibonacci(int n){
        if (n == 0){
            return 0;
        }
        if (n == 1){
            return 1;
        }

        // f(n) = f(n-1)[previous] + f(n-2)[previous ka prevoius]
        //n = 2 // 0 , 1, 1 , 2, 3,5,8
        //  f(2) = f(1) + f(0) = 0+1=1
        //  f(3) = f(2) + f(1) = 1+1=2

        return fibonacci(n-1) + fibonacci(n-2);

    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value ");
        int n = sc.nextInt();
        int result = fibonacci(n);
        System.out.println("Fibonacci number is: " + result);

    }
}
