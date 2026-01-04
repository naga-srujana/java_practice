import java.util.Scanner;

public class Temp_converter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temparature =");
        double temp=sc.nextDouble();
        System.out.println("Enter unit(C or F) of given temparature=");
        char unit=sc.next().charAt(0);
        if(unit=='C' || unit=='c'){
            double f=(temp*9/5)+32;
            System.out.println("temparature in Fahrenheit="+f);

        }
        else if(unit=='F'||unit=='f'){
            double c=(temp-32)*5/9;
            System.out.println("In celcius="+ c);
        }
        else{
            System.out.println("Invalid");
        }
        sc.close();
    }
}
