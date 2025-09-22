/*wap to print  the product of all odd digits present in the given number*/
import java.util.Scanner;
public class digitprogram12 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("program to print product of all odd digits present in a number");
        System.out.println("enter your number  : ");
        int a= sc.nextInt();
        System.out.println("product of all even odd present  in "+a+" are : ");
        int product =1;
        while(a>0){
            int ld=a%10;
            if(ld%2==1) {
                product = product * ld;
            }
            a=a/10;
        }
        System.out.println(product);
    }
}
