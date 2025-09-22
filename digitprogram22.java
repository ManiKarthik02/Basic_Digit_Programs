/* wap to find the sum of factorial of only the even digits present in the given number
* eg:num=1234
* sum of factorial of even digits =4!+2!=26*/
import java.util.Scanner;
public class digitprogram22 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number :");
        int a= sc.nextInt();
        int temp=a;
        int sum=0;
        while(a>0){
            int ld=a%10;
            int fact=1;
            if(ld%2==0){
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
