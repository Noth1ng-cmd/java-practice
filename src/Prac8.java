import java.util.Scanner;

public class Prac8 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // gets the total average 
    System.out.println("Give the first number: ");
    int num1 = Integer.valueOf(scanner.nextLine());
    System.out.println("Give the second number: ");
    int num2 = Integer.valueOf(scanner.nextLine());
    System.out.println("Give the three number: ");
    int num3 = Integer.valueOf(scanner.nextLine());

    // the "(double) 3" is called type-casting, converting the whole number into double
    double res = (num1 + num2 + num3) / (double) 3;

    System.out.println("The average is: " + res);
  }
}
