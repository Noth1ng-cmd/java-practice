import java.util.Scanner;

public class Prac6 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    // Addition
    System.out.println("Addition:");
    System.out.println("Input the 1st number:");
    int first = Integer.valueOf(scan.nextLine());
    System.out.println("Input the 2nd number");
    int second = Integer.valueOf(scan.nextLine());

    int result = first + second;

    System.out.println(first + " + " + second + " = " + (result));

    // Multiplication
    System.out.println("Multiplication:");
    System.out.println("Input first number: ");
    int num1 = Integer.valueOf(scan.nextLine());
    System.out.println("Input second number: ");
    int num2 = Integer.valueOf(scan.nextLine());

    int res = num1 * num2;

    System.out.println(num1 + " x " + num2 + " = " + res);
  }
}
