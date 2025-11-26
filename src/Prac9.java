import java.util.Scanner;

public class Prac9 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Input the 1st number: ");
    int num1 = Integer.valueOf(scan.nextLine());
    System.out.println("Input the 2nd number: ");
    int num2 = Integer.valueOf(scan.nextLine());

    System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
    System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
    System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
    System.out.println(num1 + " / " + num2 + " = " + ((double) num1 / num2));
  }
}
