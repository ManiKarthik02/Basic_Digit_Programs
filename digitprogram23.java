/* wap to find the sum of factorial of only the odd digits present in the given number
 * eg:num=1234
        * sum of factorial of odd digits =1!+3!=7 only try*/
import java.util.Scanner;
public class digitprogram23 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number : ");
        int a= sc.nextInt();
        int sum=0;
        while (a>0){
            int ld=a%10;
            int fact=1;
            if(ld%2==1){
                for(int i=1;i<=ld;i++){
                    fact=fact*i;
                }
                sum=sum+fact;
            }
            a=a/10;
        }
        System.out.println(sum);
    }
}
