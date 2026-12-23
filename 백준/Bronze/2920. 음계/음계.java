

// c d e f g a b C
// 입력 값과 비교
// 1. 1~8 순서대로 입력했다면 ascending
// 2. 8~1 순서대로 입력했다면 descending
// 3. 1번과 2번에 해당하지않는다면 mixed

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean isAsc = true;
        boolean isDesc = true;

        for(int i = 0; i < 8; i++){
            int sound = sc.nextInt();

            if(sound != (i + 1)){
                isAsc = false;
            }
            if(sound != (8- i)){
                isDesc = false;
            }
        }

        if(isAsc){
            System.out.println("ascending");
        } else if (isDesc) {
            System.out.println("descending");
        } else {
            System.out.println("mixed");
        }

    }
}
