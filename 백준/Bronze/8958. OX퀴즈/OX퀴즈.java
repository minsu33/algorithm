

// 테스트 케이스 수 입력 n
// 문제의 점수는 연속된 0개수 ex. OXOO -> 1+0+1+2
// score = 0
// o를 만나면 score++ 후 total += score
// x를 만나면 score = 0으로 초기화


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine(); // 공백 없애기

        for(int i = 0; i < n; i++){

            String quiz = sc.nextLine();

            int score = 0;
            int total = 0;

            for(int j = 0; j < quiz.length(); j++){

                if(quiz.charAt(j) == 'O'){
                    score++;
                    total += score;
                } else {
                    score = 0;
                }
            }

            System.out.println(total);
        }


    }
}
