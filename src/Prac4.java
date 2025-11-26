import java.util.Scanner;

public class Prac4 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.println("How many days would you like to convert to seconds?");
    int days = Integer.valueOf(scan.nextLine());
    int result = days * 86400;

    System.out.println(result);
  }
}
