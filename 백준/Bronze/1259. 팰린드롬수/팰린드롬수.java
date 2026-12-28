

// 입력은 여러 개의 테스트 케이스 0을 입력하면 종료 while문
// 출력 팰린드 이면 yes 아니면 no
// 12321

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            String s = sc.next();

            if(s.equals("0")){
                break;
            }

            boolean isPal = true;

            for(int i =0; i < s.length(); i++){
                if(s.charAt(i) != s.charAt(s.length() -1 -i)){
                    isPal = false;
                    break;
                }
            }
            if (isPal){
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }
    }
}
