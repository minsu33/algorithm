

// 브루트 포스 문제
// 분해합이란 N과 N을 이루는 각 자릿수를 더한를 뜻함 ex) 245 = 245 + 2 + 4 + 5 => 256 즉 245는 256의 생성자
// 최솟값 나오면 break, 생성자가 없으면 0


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // 137

        int result = 0;

        for (int i = 0 ; i < n ; i ++) {
            int num = i; // 각 자릿수가 될 값
            int sum = i; // 각 자릿수 더할 기본 값

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            if (sum == n) {
                result = i;
                break;
            }
        }
        System.out.println(result);



    }
}
