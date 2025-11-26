import java.util.Scanner;

public class Prac7 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    // Calculate the average number
    System.out.println("Give the first number: ");
    int num1 = Integer.valueOf(scan.nextLine());
    System.out.println("Give the second number: ");
    int num2 = Integer.valueOf(scan.nextLine());

    // the "(double) 2" is called type-casting, converting the whole number into double
    double result = (num1 + num2) / (double) 2;

    System.out.println("The average is: " + result);
  }
}
