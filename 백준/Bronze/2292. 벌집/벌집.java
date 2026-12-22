

import java.util.Scanner;

// n 입력 받기
// 1 (1개)-> 1
// 2~7 (6개) -> 2
// 8~19(12개) -> 3
// 20~37(18개) -> 4
// 38~61(24개) -> 5
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int range = 1; // 외각 숫자 범위
        int count = 1; // 방 건너는 수

        while(range < n){

            range = range + (6 * count); 
            count++;

        }
        System.out.println(count);

    }
}

