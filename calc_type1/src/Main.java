import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 첫 번째 숫자 입력
        System.out.print("첫 번째 숫자를 입력하세요: ");
        double num1 = sc.nextDouble();

        // 연산자 입력
        System.out.print("연산자를 입력하세요 (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // 두 번째 숫자 입력
        System.out.print("두 번째 숫자를 입력하세요: ");
        double num2 = sc.nextDouble();

        double result;

        // if문으로 연산자 판별
        if (operator == '+') {
            result = num1 + num2;
            System.out.println("결과: " + result);
        } else if (operator == '-') {
            result = num1 - num2;
            System.out.println("결과: " + result);
        } else if (operator == '*') {
            result = num1 * num2;
            System.out.println("결과: " + result);
        } else if (operator == '/') {
            if (num2 != 0) {
                result = num1 / num2;
                System.out.println("결과: " + result);
            } else {
                System.out.println("0으로 나눌 수 없습니다.");
            }
        } else {
            System.out.println("올바르지 않은 연산자입니다.");
        }

        sc.close();
    }
}
