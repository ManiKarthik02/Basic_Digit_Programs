/*wap to find the sun of exponential value of even digits to the count of digits present in the given number
* eg:num=1234
        * count=4
        * sum=2^4+4^4*/
import java.util.Scanner;
public class digitprogram24 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        int count=0;
        int sum=0;
        while (a>0){
            a=a/10;
            count++;
        }
        while(temp>0){
            int ld=temp%10;
            int exp=1;
            if(ld%2==0){
                for(int i=1;i<=count;i++){
                    exp=exp*ld;
                }
                sum=sum+exp;
            }
            temp=temp/10;
        }

        System.out.println(sum);
    }

}
