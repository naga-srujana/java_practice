import java.util.Scanner;

public class Palindrome_checker {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string=");
        String s=sc.nextLine();
        String low=s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String rev=new StringBuilder(low).reverse().toString();
        if(s.equals(rev)){
            System.out.println("IT IS A PALINDROME");
        }
        else{
            System.out.println("NOT A PALINDROME");
        }
        sc.close();
    }
   
}
