import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 숫자를 입력하세요: ");
        double num1 = sc.nextDouble();

        System.out.print("연산자를 입력하세요 (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("두 번째 숫자를 입력하세요: ");
        double num2 = sc.nextDouble();

        double result;

        sc.close();
    }
}
