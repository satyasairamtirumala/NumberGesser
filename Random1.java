
import java.util.*;
public class Random1{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        Random obj=new Random();
        int num=obj.nextInt(100);
        int count=0;
        while(count<5){
            System.out.println("Enter the number");
            int n=sc.nextInt();
            if(n==num){
                System.out.println("Correct answer");
                break;
            }
            else if(n<num){
                System.out.println("big than"+n);
            }
            else{
                System.out.println("smalll than"+n);
            }
        }
    }
}
