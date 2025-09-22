/* wap to check whether the given number is prime or not
* prime number: the number that has exactly 2 factors
* eg: 2 factors of 2 are --(1,2)..
*      2 is a prime number */
import java.util.Scanner;
public class digitprogram1 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("to check for prime for  number ");
        int n= sc.nextInt();
        int count=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println(n+" is a prime number");
        }
        else {
            System.out.println(n+ "is not a prime number");
        }
    }
}
