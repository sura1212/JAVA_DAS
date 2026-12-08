 import java.util.Scanner;
public class Complexit29 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;

        while (temp > 1 && temp % 2 == 0) {
            temp = temp / 2;
        }

        if (temp == 1) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }

        
    }
}
    

