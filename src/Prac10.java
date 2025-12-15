import java.util.Scanner;

public class Prac10 {
  public static void main(String[] args){
    Scanner scan = new Scanner(System.in);

    // Input the speed
    System.out.println("Give speed: ");
    int speed = Integer.valueOf(scan.nextLine());

    // Checks if the inputted speed is less than 120
    // if speed is less than 120 it'll print the empty string
    // if speed is greater than 120, print Speeding Ticket
    if (speed < 120) {
      System.out.println("");
    } else if (speed > 120) {
      System.out.println("Speeding ticket!");
    }
  }
}
