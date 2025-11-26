import java.util.Scanner;

public class Prac2 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("I will tell you some story but i need some information first:");
    System.out.println("What's ur name?");
    String name = input.nextLine();
    System.out.println("Nice to meet you " + name);
    System.out.println("Btw, my name is Doe. What's your job?");
    String job = input.nextLine();
    System.out.println("Oh, you're currently " + job + " It's alright you're gonna find one very soon trust God's Timing");
  }
}
