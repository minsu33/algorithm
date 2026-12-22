
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // 전체 참가자 수

        int[] size = new int[6];
        for (int i = 0; i < 6; i++) {
            size[i] = sc.nextInt();
        }

        int t = sc.nextInt(); // 티셔츠
        int p = sc.nextInt(); // 펜

        int shirtCount = 0;

        for (int i = 0; i < 6; i++) {
            shirtCount += size[i] / t;
            if (size[i] % t != 0) { // 딱 안떨어질 경우 묶음 하나 더 사기
                shirtCount++;
            }
        }

        int penBundle = n / p; // 묶음
        int penOne = n % p; // 낱개

        System.out.println(shirtCount);
        System.out.println(penBundle + " " + penOne);
    }
}
