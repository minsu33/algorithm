

import java.util.Scanner;

// 해시 함수 - 각기 다른 값을 넣어도 고정된 길이의 값으로 나옴
// 문자열 길이 l , 문자열 입력
// long M = 1234567891;, long result = 0;, long pow = 1;
// ( result + (해당 문자 * 31) ) % m 오버플로우 방지

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int l = sc.nextInt();
        String str = sc.next();

        long r = 31;
        long m = 1234567891;

        long result = 0;
        long pow = 1;

        for (int i = 0; i < l; i++) {
            // 'a' -> 1, 'b' -> 2, 으로 변환
            int val = str.charAt(i) - 'a' + 1; // 'a' = 97

            result = (result + val * pow) % m;

            pow = (pow * r) % m;
        }

        System.out.println(result);
    }
}



