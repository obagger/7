import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your first number");
        int value1 = scanner.nextInt();
        System.out.println("Enter your second number");
        int value2 = scanner.nextInt();
        System.out.println("Enter your third number");
        int value3 = scanner.nextInt();
        int answer = twoNumbers(value1, value2, value3);
        System.out.println(answer);
    }
    public static int twoNumbers ( int valueA, int valueB, int valueC){
      int product = (valueA + valueB) * valueC;
      return product;
    }
}