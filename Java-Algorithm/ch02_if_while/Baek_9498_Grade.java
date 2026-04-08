package ch02_if_while;
import java.util.Scanner;

public class Baek_9498_Grade {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int grade = sc.nextInt();

    if (90 <= grade && grade <= 100) {
        System.out.println("A");
    } else if (80 <= grade && grade < 90) {
        System.out.println("B");
    } else if (grade >= 70 && grade < 80) {
        System.out.println("C");
    } else if (grade >= 60 && grade < 70) {
        System.out.println("D");
    } else {
        System.out.println("F");
    }
    }
}