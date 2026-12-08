import java.util.Scanner;

public class Complexity14 {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the  num");
        int num=sc.nextInt();
        int mut=1;
        while (num>0) {
            int re=num%10;
            mut=mut+mut*re;
            num=num/10;
            
        }
        System.out.println("count="+mut);
}
}
