
// 두 자연수 Scanner 입력
// gcd 최대 공약수, lcm 최소 공배수
// 최대 공약수 두 수 중 작은 자연수로 반복하면서 나머지가 0 인 공통 수 찾기
// 최소 공배수 두 수 중 큰 수에서 두 자연수 나머지 0인 공통수, 없으면 큰 수만큼 더하기

//import java.util.Scanner;
//
//public class Boj_2609 {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int gcd = 1;
//
//        for (int i = Math.min(a,b); i >= 1; i--){
//            if (a % i == 0 && b % i== 0){
//                gcd = i;
//                break;
//            }
//        }
//
//        int max = Math.max(a, b);
//        int lcm = max;
//        while(true){
//            if(lcm % a == 0 && lcm % b == 0){
//                break;
//            }
//            lcm += max;
//        }
//        System.out.println(gcd);
//        System.out.println(lcm);
//    }
//}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int gcd = getGcd(a, b);
        int lcm = (a * b) / gcd;

        System.out.println(gcd);
        System.out.println(lcm);
    }


        public static int getGcd(int a, int b){
            while(b != 0){
                int r = a % b;
                a = b;
                b = r;
            }
            return a;
        }

    }

