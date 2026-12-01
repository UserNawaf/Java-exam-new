import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Q1 :


        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter Frist Number");
        int num1 = input.nextInt();

        System.out.println("Please Enter Secoud Number");
        int num2 = input.nextInt();

        System.out.println("Please Enter Third Number");
        int num3 = input.nextInt();

        if (num1 > num2 || num1 > num3) {
            System.out.println("The largest number is " + num1);
        } else if (num2 > num1 || num2 > num3) {
            System.out.println("The largest number is " + num2);
        } else if (num3 > num1 || num3 > num2) {
            System.out.println("The largest number is " + num3);
        } else {
            System.out.println("Equal");
        }


        // Q2 :

        System.out.println("Please Enter your name");
        String name= input.next();
        int size = name.length();
        System.out.println("character index : "+  size);



        // Q3:

        System.out.println("Please Enter Number");
        int num = input.nextInt();

        for (int i = 0; i <= num; i++) {

            System.out.println(i);

        }

    }

    // Q4 :

    /*

    int [] numbers = {10, -21 , 30, 31, -25};

    for (int sum; numbers);
    {
        int postive=0;

        if(number>postive){
            System.out.println("The number is postive");
        }

        else{
            System.out.println("The number is negative");
        }

    }
}
*/


    //  Q5 ;




    //* String [] names = "Tuwaiq", "Bootcamp" ,"Student", "JAVA"]


    ArrayList<String> names = new ArrayList<>();

    {
        names.add("Tuwaiq");
        names.add("Bootcamp");
        names.add("Student");
        names.add("JAVA");



    }

}












