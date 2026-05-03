import java.util.Scanner;

public class MyClass {
  public static void main(String[] args){
      
      Scanner scn = new Scanner(System.in);
      
      System.out.print("Enter a String : ");
      String str = scn.nextLine();
      System.out.println("The string value is " + str);
      
      System.out.print("Enter a number : ");
      int num = scn.nextInt();
      System.out.println("The integer value is " + num);
      
      System.out.print("Enter a float : ");
      float fnum = scn.nextFloat();
      System.out.println("The float value is " + fnum);
      
  
  }
}