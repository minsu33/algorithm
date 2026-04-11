import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();

        int total = minute - 45 ;

        if(total < 0 && hour == 0) {
            System.out.printf("23 %d", 60 + total);
        } else if (total < 0) {
            System.out.printf("%d %d", hour-1, 60 + total);
        }
        else {
            System.out.printf("%d %d", hour, total);
        }




    }
}

