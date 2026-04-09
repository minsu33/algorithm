import java.util.Scanner;

public class Main {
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
            System.out.printf("%d %d",  (hour + sum / 60) % 24 , sum % 60);
        }
        else
            System.out.printf("%d %d", hour + sum / 60, sum % 60);
    }
}