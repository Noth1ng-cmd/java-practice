import java.util.Scanner;

public class Prac5 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("Input the 1st number:");
    int first = Integer.valueOf(scan.nextLine());
    System.out.println("Input the 2nd number");
    int second = Integer.valueOf(scan.nextLine());

    int result = first + second;

    System.out.println("The sum of the number is " + (result));
  }
}
