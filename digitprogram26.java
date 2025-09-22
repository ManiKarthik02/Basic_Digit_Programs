/* wap to find the sum of factors of number*/
import java.util.Scanner;
public class digitprogram26 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number: ");
        int a=sc.nextInt();
        int sum=0;
        System.out.println("sum of factors of "+a+" is : " );
        for(int i=1;i<=a;i++){
            if(a%i==0){
                sum=sum+i;
            }
        }
        System.out.println(sum);
    }
}
