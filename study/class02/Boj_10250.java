package class02;

import java.util.Scanner;

public class Boj_10250 {
    public static void main(String[] args) {

        int i = 1;

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (num >= 1) {

            while(i <= num) {

                int h = sc.nextInt();
                int m = sc.nextInt();
                int n = sc.nextInt();

                int floor; // 층 수
                int number; // 호수

                // 6 12 10 -> 402(YXX)
                // n % h -> floor
                // (n / h) + 1 -> number

                if (n > (h * m)) {
                    break;
                }

                floor = n % h;
                number = (n / h) + 1;

                // 꼭대기층 층 일 때
                if (floor == 0) {
                    floor = h;
                    number = (n / h);

                    System.out.println((floor * 100) + number);
                } else {
                    System.out.println((floor * 100) + number);
                }

                i++;
            }
        }
    }
}
