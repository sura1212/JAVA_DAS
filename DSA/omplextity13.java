import java.util.Scanner;

public class omplextity13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the  num");
        int num=sc.nextInt();
        int count=0;
        while (num>0) {
            int re=num%10;
            count=count+1;
            num=num/10;
            
        }
        System.out.println("count="+count);

    }
    
}
