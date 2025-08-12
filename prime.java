import java.util.Scanner;
public class prime{
    public static void main(String[] args){
        System.out.println("JNTUH COLLEGE OF ENGINEERING , MAHABUBABAD");
        System.out.println("**********************");
        System.out.println("Prime Numbers : ");
        Scanner p = new Scanner(System.in);
        System.out.println("Enter a numnber : ");
        int a = p.nextInt();
        int c = 0;
        int i;
        for (i = 1;i <=a ;i++ ){
            if (a%i == 0){
                c++;
            }
        }
        if (c == 2){
            System.out.println(a + " " + "Is a Prime Number");
        }
        else{
            System.out.println(a + " " + "Is not a Prime Number");
        }
    }
}