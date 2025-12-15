import java.util.Scanner;

public class prac14 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    // ask for user's age
    System.out.println("How old are you? ");

    // The Integer.valueOf(scan.next()) converts the scanner CLI into an integer
    // since its automatic data type is a string
    // we create a int age variable to store the converted string data type
    int age = Integer.valueOf(scan.next());

    // checks if the inputted value is less than 18
    // print not an adult
    // if its greater than 18, you're an adult
    if (age < 18) {
      System.out.println("You are not an adult");
    } else {
      System.out.println("You are an adult");
    }
  }
}
