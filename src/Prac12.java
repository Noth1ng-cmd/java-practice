import java.util.Scanner;

public class Prac12 {
  public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);

      // input year
      System.out.println("Give year: ");
      int year = Integer.valueOf(scan.nextLine());

      if (year < 2015) {
        System.out.println("Ancient History!");
      } else {
        System.out.println("");
      }
  }
}
