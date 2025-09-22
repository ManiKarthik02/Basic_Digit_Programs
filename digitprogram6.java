/*wap to print  the total number of odd digits present in the given number*/
import java.util.Scanner;
public class digitprogram6 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print total number of odd digit in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        System.out.println("total number of odd digits in "+a+" are : ");
        int count=0;
        while(a>0){
            int ld=a%10;
            if(ld%2==1){
                count++;
            }
            a=a/10;
        }
        System.out.println(count);
    }
}
