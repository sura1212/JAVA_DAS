import java.util.Scanner;

public class Complexit26 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
         int power = 1;
        while (power <= num) {

            System.out.println(power);

            power = power * 2;
        }
    }
    
}
