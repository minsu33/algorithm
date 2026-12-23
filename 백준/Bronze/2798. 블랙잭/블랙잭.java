

// 카드 갯수 n, 카드 합 m 입력받기
// 크기가 n인 배열 숫자 받기
// 3장 카드 합이 m과 같다면 바로 출력, m보다 크면 continue, m보다 작으면 반복
// 0 1 2 3 4
// 012 013 014 023 024 034
// 123 124 134
// 234
// 삼중 for문을 통해 풀기.


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int max = sc.nextInt();

        int[] number = new int[n];

        for(int i = 0; i < number.length; i++){
            number[i] = sc.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < (n-2); i++){ // 첫번째 뽑을 수, 즉 남은 수 2개가 있어야함
            for (int j = i + 1; j < (n-1); j++){ // 두번째 뽑을 수, 남은 수 1개 존재
                for(int k = j + 1; k < n; k ++){ // 끝까지 뽑기
                    int current = number[i] + number[j] + number[k];

                    if (current <= max && current > sum){
                        sum = current;
                    }
                }
            }
        }
        System.out.println(sum);

    }
}
