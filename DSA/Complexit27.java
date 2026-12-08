import java.util.Scanner;

public class Complexit27 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int count = 0;

        while (num > 0) {

            num = num / 5;
            count++;
        }

        System.out.println("Number of divisions: " + count);
    }
}
