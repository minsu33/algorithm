package ch02_if_while;

import java.util.Scanner;

public class Baek_2525_AiTimer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int time = sc.nextInt();

        int sum = minute + time;

        if (sum < 60){
            System.out.printf("%d %d", hour, sum);
        }
        else if(hour + sum / 60 >= 24){
            System.out.printf("%d %d",  (hour + sum / 60) % 24 , sum % 60); // 24시부턴 00시로 나타내기 위해
        }
        else
            System.out.printf("%d %d", hour + sum / 60, sum % 60);


        // 더 나은 코드

//        int totalminute = (hour * 60) + minute + sum; > 분으로 다 합침
//
//        int finalH = (totalminute / 60) % 24; > 시간 구하기 24시가 넘어가면 0부터 시작하기 위해 24로 나눔
//        int finalM = totalminute % 60;
//
//        System.out.println(finalH + " " + finalM);
    }
}