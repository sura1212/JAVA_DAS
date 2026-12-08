import java.util.Scanner;

public class Complexity11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int num1=sc.nextInt();
        System.out.println("square="+(num*num) );
        System.out.println("sum="+(num+num1));
        if(num>0){
            System.out.println("num  is positive ");
        }
        else{
            System.out.println("num is negative ");
        }
        for(int i=1;i<=num; i++){
            System.out.print(i);
        }
        System.out.println();
        int sum=0;
         for(int i=1;i<=num; i++){
           sum=sum+i;
        }
         System.out.println("sum="+sum);
    }
    
}
