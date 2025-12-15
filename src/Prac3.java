import java.util.Scanner;

public class Prac3 {
  public static void main(String[] args) {
    System.out.println("Insert a number: ");
    Scanner scanner = new Scanner(System.in);

    int num = Integer.valueOf(scanner.nextLine());

    System.out.println(num);

    System.out.print("Santa does not exist? ");
    boolean yesorno = Boolean.valueOf(scanner.nextLine());

    System.out.println("True or false? " + yesorno);

  }
}
