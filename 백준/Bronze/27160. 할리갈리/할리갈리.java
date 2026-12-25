
// 카드 갯수 n 입력
// 과일 담을 배열 생성
// boolean으로 비교

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] fruits = new int[4];

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int count = sc.nextInt();

            if (name.equals("STRAWBERRY")) {
                fruits[0] += count;
            } else if (name.equals("BANANA")) {
                fruits[1] += count;
            } else if (name.equals("LIME")) {
                fruits[2] += count;
            } else if (name.equals("PLUM")) {
                fruits[3] += count;
            }
        }

        boolean hasFive = false;
        for (int i = 0; i < 4; i++) {
            if (fruits[i] == 5) {
                hasFive = true;
                break;
            }
        }

        if (hasFive) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
