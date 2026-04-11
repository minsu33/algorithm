package ch02_if;

import java.util.Scanner;

public class Back_2884_Timer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();

        // 세가지 상황
        // 1. minute >= 45 -> hour, minute - 45
        // 2. minute < 45  -> hour -1, minute + 15 (ex. minute = 20 -> minute - 45 = 35분)
        // 3. minute < 45 && hour -1 < 0 -> 23, minute + 15

        if (minute < 45) {
            hour --;
            minute += 15;
            if (hour < 0){
                hour = 23;
            }
        else {
            minute -= 45;
            }
        }
        System.out.printf("%d %d", hour, minute);
    }
}
