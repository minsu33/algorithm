import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            int num3 = sc.nextInt();

            if (num1 == 0 && num2 == 0 && num3 == 0) {
                break;
            }

            int max = num1;
            if (max < num2) {
                max = num2;
            }
            if (max < num3) {
                max = num3;
            }
            if ((num1 * num1) + (num2 * num2) + (num3 * num3) == 2 * (max * max)) {
                System.out.println("right");
            } else {
                System.out.println("wrong");
            }
        }
    }
}
