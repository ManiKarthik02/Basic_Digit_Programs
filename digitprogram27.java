/* wap to reverse a given number*/
import java.util.Scanner;
public class digitprogram27 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        int rev =0;
        while (a>0){
            int ld=a%10;
            rev = rev *10+ld;
            a=a/10;
        }
        System.out.println("reverse of "+temp+" is : "+rev);
    }
}
