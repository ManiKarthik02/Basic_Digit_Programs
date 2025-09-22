/* wap to find exponential value of each digit to its
* count number of digits
* eg:num=1234;
* count=4;
* 4--4^4
* 3--3^4
* 2--2^4
* 1--1^4*/
import java.util.Scanner;
public class digitprogram20 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        int temp1=a;
        int count=0;
        while (a>0){
            a=a/10;
            count++;
        }
        while(temp>0){
            int ld=temp%10;
            int exp=1;
            for(int i=1;i<=count;i++){
                exp=exp*ld;
            }
            temp=temp/10;
            System.out.println("exponential value of "+ld+" to the power "+count+" is : " +exp);
        }
    }
}
