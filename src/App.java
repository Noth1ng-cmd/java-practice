import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // this is a single comment
        /* this is a multi line comment */
        // "sout" to create System.out.println(); immediately
        System.out.println("Hello, World!");
        
        
        System.out.println("Write a message:");
        // Create a tool for reading user input and name it scanner
        Scanner scanner = new Scanner(System.in);

        // We'll read the string written by the user and assign it
        String text = scanner.nextLine();

        System.out.println(text);
    }
}
