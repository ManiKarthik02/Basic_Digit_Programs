/* wap to find the sum of exponential value of each digit to its count number of digits*/
import java.util.Scanner;
public class digitprogram21 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        int count=0;
        int sum=0;

        while (a>0){
            a=a/10;
            count++;
        }
        while (temp>0){
            int ld=temp%10;
            int exp=1;
            for(int i=1;i<=count;i++){
                exp=exp*ld;
            }
            sum=sum+exp;
            temp=temp/10;
        }
        System.out.println(sum);

    }
}
