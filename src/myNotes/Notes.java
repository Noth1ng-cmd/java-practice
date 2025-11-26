package myNotes;

import java.util.Scanner;

public class Notes {
  public static void main(String[] args) {
    
    // This is a single line comment
    /* This is a multi-ine comment */

    // This is a print 
    System.out.println("Hello World!");

    // This is a scanner, it accepts user input
    // We declare the Scanner first then put a variable
    Scanner scanner = new Scanner(System.in);

    // This is how we call the scanner
    // by creating a new variable to put the scanner.nextLine()
    String text = scanner.nextLine();

    // This will print the text 
    System.out.println(text);
  }
}
