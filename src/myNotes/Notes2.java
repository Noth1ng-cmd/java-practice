package myNotes;

import java.util.Scanner;

public class Notes2 {
  public static void main(String[] args) {
    // Diffrent data types

    // Java have two different ways to declare a variable

    // 1. Declare the data types
    String characters;
    int wholeNumber;
    double floatingPoint;
    boolean trueOrFalse;

    characters = "Hello";
    wholeNumber = 2;
    floatingPoint = 2.1;
    trueOrFalse = false;

    // 2. Assign the value already
    String text = "Hi";
    int num = 1;
    double point = 3.2;
    boolean yesNo = true;


    // We'll show the proper way of re-assigning a value to a variable
    // But first we'll demonstrate the wrong way of re-assigning  
    /* 
    You can see here is the wrong way of re-assigning a value to a variable

    String nam = "Hello";
    String nam = "Hi";

    */

    // Proper way of re-assigning a value to a variable
    int nums = 100;
    System.out.println("The value of the variable nums is " + nums);

    nums = 200; 
    System.out.println("The value of variable nums is now " + nums);

    // So in text-based user interfaces the user's input is always read as a string
    // In order for us to change it, we need to convert the string with tools from Java

    String example = "34";
    int valu = Integer.valueOf(example);

    // If we run the program it shows the converted value
    System.out.println(valu);

    
  }
}
