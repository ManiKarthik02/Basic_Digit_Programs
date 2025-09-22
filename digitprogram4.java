/*wap to print all the odd digits present in the given number*/
import java.util.Scanner;
public class digitprogram4 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print all odd digit in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        System.out.println("odd digits in "+a+" are : ");
        while(a>0){
            int ld=a%10;
            if(ld%2==1){
                System.out.println(ld);
            }
            a=a/10;
        }
    }
}
