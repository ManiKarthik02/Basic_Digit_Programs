/*wap to find the sum of factorial of each digit present in the given number
eg:num=1234
sum of the factorial of each digit=4!+3!+2!+1!
4!=4*3*2*1*/
import java.util.Scanner;
public class digitprogram19 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number :");
        int a=sc.nextInt();
        int sum=0;
        while (a>0){
            int ld=a%10;
            int fact=1;
            for(int i=1;i<=ld;i++){
                fact=fact*i;
            }

            a=a/10;
            sum=sum+fact;
        }
        System.out.println("sum of factorial of each digit present in the given number "+sum);
    }
}
