// 숫자 전체 n개 입력받기
// 각 숫자 입력 받기 (배열로)
// 배열에서 하나씩 꺼내서 소수 검사 후 출력
// 1 -> 소수 X , 2 -> 유일한 짝수 소수
// [1, 2, 3, 11, 21]
// n == 1 continue, n == 2 count++ , 1부터 number - 1까지 나눠서 나머지가 0인게 있으면 소수

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] number = new int[n];

        int count = 0;

        for(int i = 0 ; i < number.length ; i++){
            number[i] = sc.nextInt();

            if (number[i] == 1) {
                continue;
            }
            if (number[i] == 2) {
                count++;
                continue;
            }

            boolean isPrime = true;

            for (int j = 2 ; j < number[i] ; j ++) {
                if (number[i] % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                count++;
            }
        }

        System.out.println(count);

    }
}
