import java.util.Scanner;

public class Student_grade_calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.of grades=");
        int n=sc.nextInt();
        int[] grades=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            System.out.println("Enter grade " +(i+1)+" :");
            grades[i]=sc.nextInt();
            sum+=grades[i];
        }
        double avrg=(double) sum/n;
        System.out.println("Average of grades is="+avrg);

        if(avrg>=90){
            System.out.println("Grade A");
        }
         if(avrg>=80){
            System.out.println("Grade B");
        }
         if(avrg>=70){
            System.out.println("Grade C");
        }
         if(avrg>=60){
            System.out.println("Grade D");
        }
        else{
            System.out.println("Grade F");
        }
        sc.close();
    }
}
