

// 입력 a, b, c 받기
// result = a * b * c
// arr[10] 만들고, 일의 자리 수만큼 배열 값 올리기
// 반복 출력

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int result = a * b * c;

        int[] number = new int[10];

        while(result > 0) {
            int digit = result % 10;
            number[digit]++;
            result /= 10;
        }
        for(int i = 0; i <= 9; i++){
            System.out.println(number[i]);
        }

    }
}
