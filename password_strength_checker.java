import java.util.Scanner;

public class password_strength_checker {
    public static void checkPassword(String pswrd) {
        int upper = 0, lower = 0, special = 0, digits = 0, len;
        char ch;
        len = pswrd.length();

        if (len < 6) {
            System.out.println("Password must be at least 6 characters long!\n");
            return;
        } else {
            for (int i = 0; i < len; i++) {
                ch = pswrd.charAt(i);
                if (Character.isUpperCase(ch)) {
                    upper++;
                } else if (Character.isLowerCase(ch)) {
                    lower++;
                } else if (Character.isDigit(ch)) {
                    digits++;
                } else {
                    special++;
                }
            }
        }

        if (upper != 0 && lower != 0 && digits != 0 && special != 0) {
            if (len >= 10) {
                System.out.println("The strength of password is strong.\n");
            } else {
                System.out.println("The strength of password is medium.\n");
            }
        } else {
            if (upper == 0)
                System.out.println("Password must contain at least one uppercase character!\n");
            if (lower == 0)
                System.out.println("Password must contain at least one lowercase character!\n");
            if (special == 0)
                System.out.println("Password must contain at least one special character!\n");
            if (digits == 0)
                System.out.println("Password must contain at least one digit!\n");
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Please enter password: ");
        String pswrd = scan.nextLine();

        scan.close();

        checkPassword(pswrd);
    }
}

