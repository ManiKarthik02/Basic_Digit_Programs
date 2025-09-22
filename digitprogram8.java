/*wap to print  the sum of all even digits present in the given number*/
import java.util.Scanner;
public class digitprogram8 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print sum of all even digits present in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        System.out.println("sum of all even digits present  in "+a+" are : ");
        int sum =0;
        while(a>0){
            int ld=a%10;
            if(ld%2==0) {
                sum = sum + ld;
            }

            a=a/10;
        }
        System.out.println(sum);
    }
}
