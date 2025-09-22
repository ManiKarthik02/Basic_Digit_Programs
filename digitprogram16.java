//wap to find factors of odd digits in a number
import java.util.Scanner;
public class digitprogram16 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        while(a>0){
            int ld=a%10;
            if(ld%2==1){
                System.out.println("factors of "+ld+" are : ");
                for(int i=1;i<=ld;i++) {
                    if (ld % i == 0) {
                        System.out.println(i);
                    }
                }
            }
            a=a/10;
        }
    }
}
