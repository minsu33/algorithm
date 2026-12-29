
// 입력 - 테스트 케이스 t, 각 케이스마다 층수 k, 호수 n
// 처리 - 15x15 배열 만들어서 0층 채우고 자기 집 = 왼쪽 집 수 + 아랫집 수
// 출력 - t번 반복하고 apt[k][n] 출력


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] apt = new int[15][15];

        // 0층 채우기
        for(int i = 1; i <= 14; i ++){
            apt[0][i] = i;
        }

        // 1~14층 채워넣기
        for(int i = 1; i <= 14; i++){
            for(int j = 1; j <= 14; j ++){
                apt[i][j] = apt[i][j-1] + apt[i-1][j];
            }
        }

        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int k = sc.nextInt();
            int n = sc.nextInt();
            System.out.println(apt[k][n]);
        }


    }
}
