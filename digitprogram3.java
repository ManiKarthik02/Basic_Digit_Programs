/*wap to print count of digits present in the given number*/
import java.util.Scanner;
public class digitprogram3 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print count of digits in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        int b=a;
        int count=0;
        while(a>0){
            a=a/10;
            count++;
        }
        System.out.println("total number of digits present in "+b+" are : "+count);
    }
}
