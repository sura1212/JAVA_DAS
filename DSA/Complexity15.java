import java.util.Scanner;

public class Complexity15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num=sc.nextInt();
       int largest=0;
        while (num>0) {
            int re=num%10;
            if(largest <re){
                largest=re;
            }
            
            num=num/10;
            
        }
        System.out.println(largest);
    }
    
}
