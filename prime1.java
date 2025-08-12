import java.util.Scanner;
public class prime1 {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = p.nextInt();
        System.out.println("Enter b : ");
        int b = p.nextInt(),i;
        for (i = a ; i<=b;i++){
            if(isPrime(i)){
                System.out.print(i + " ");
            }
            
        }
    }
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
