package java_string;
import java.util.Scanner;

public class String_Palindrome {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String input = scanner.nextLine();

        int left = 0;
        int right = input.length() - 1;

        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                System.out.println("The string is not a palindrome.");
                scanner.close();
                return;
            }
            left++;
            right--;
        }

        System.out.println("The string is a palindrome.");
        scanner.close();
        return;
    }
    
}
