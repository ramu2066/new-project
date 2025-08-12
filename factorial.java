import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = p.nextInt();
        int f = 1;
        for (int i =1 ; i<=a;i++){
            f *= i;
        }
        System.out.println("Factorial of " + a + " is : " + f);
    }
}
