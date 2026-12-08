import java.util.Scanner;

public class Complexity16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the num:");
        int num = sc.nextInt();

        int reverse = 0;

        while (num > 0) {
            int re = num % 10;

            reverse = reverse * 10 + re;

            num = num / 10;
        }

        System.out.println("Reverse = " + reverse);

        sc.close();
    }
}