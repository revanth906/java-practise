import java.util.Scanner;

class fibbonacci {
    public static int series(int n){
        if(n==1){
            return 0;
        }
        else if (n == 2) {
            return 1;
        } 
        else if (n == 3) {
            return 1;
        } 
        else {
            return series(n - 1) + series(n - 2);
        }
    }
}   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci number at position " + n + " = " + series(n));
    }