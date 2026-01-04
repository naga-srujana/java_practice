import java.util.Random;
import java.util.Scanner;

public class Random_password_generator {
  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter length of the password: ");
        int length = sc.nextInt();
        
        System.out.print(" Want to include uppercase letters? (yes/no): ");
        boolean includeUpper = sc.next().equalsIgnoreCase("yes");
        
        System.out.print(" Want to include numbers? (yes/no): ");
        boolean includeNums = sc.next().equalsIgnoreCase("yes");
        
        System.out.print("Want to include special characters? (yes/no): ");
        boolean includeSplChars = sc.next().equalsIgnoreCase("yes");

        String password = generatePassword(length, includeUpper, includeNums, includeSplChars);
        System.out.println("The Generated Password is: " + password);
    }

    private static String generatePassword(int length, boolean includeUpper, boolean includeNums, boolean includeSplChars) {
        String lowercaseChars = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()-_+=<>?";
        String uppercase="ABCDEFGHIJKLMNOPQRSTUVWXY";
        
        StringBuilder allCharsBuilder = new StringBuilder(lowercaseChars);
        if (includeUpper) {
            allCharsBuilder.append(uppercase);
        }
        if (includeNums) {
            allCharsBuilder.append(numbers);
        }
        if (includeSplChars) {
            allCharsBuilder.append(specialChars);
        }
        
        String allChars = allCharsBuilder.toString();
        
        Random random = new Random();
        StringBuilder pswrd = new StringBuilder();

        for (int i = 0; i < length; i++) {
            pswrd.append(allChars.charAt(random.nextInt(allChars.length())));
        }

        return pswrd.toString();
    }
}

