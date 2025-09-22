/*wap to print all the even digits present in the given number*/
import java.util.Scanner;
public class digitprogram2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print all even digit in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        System.out.println("even digits in "+a+" are : ");
        while(a>0){
            int ld=a%10;
            if(ld%2==0){
                System.out.println(ld);
            }
            a=a/10;
        }
    }
}
