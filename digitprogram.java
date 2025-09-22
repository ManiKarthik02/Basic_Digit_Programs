//wap to print all the prime digits present in the number
import java.util.Scanner;
public class digitprogram {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("prime digit inside a number");
        System.out.println("Enter your number : ");
        int a= sc.nextInt();
        int temp=a;
        while(a>0){
            int count=0;
            int ld=a%10;
            for(int i=1;i<=ld;i++){
                if(ld%i==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(ld+" is a prime number");
            }
            else {
                System.out.println(ld+ " is not a prime number");
            }
            a=a/10;
        }

    }
}

