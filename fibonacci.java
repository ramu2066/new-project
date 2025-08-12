import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        Scanner p= new Scanner(System.in);
        System.out.println("Enter a : ");
        int a = p.nextInt();
        int b = 0, c =1 , count = 0;
        for(int i = 0 ; i <= a;i++){
            System.out.println(c);
            int d = b + c;
            b = c;
            c = d;
            count++;
        }
    }
}
