//wap to find factorial of even digits in a number
import java.util.Scanner;
public class digitprogram17 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        while(a>0){
            int ld=a%10;
            int fact=1;
            if(ld%2==0) {
                System.out.println("factorial of " + ld + " are : ");
                for (int i = 1; i <= ld; i++) {
                    fact = fact * i;
                }
                System.out.println(fact);
            }
            a=a/10;
        }

    }
}

