//Name: Chanasorn Chirapongsathon 
//ID: 6787015 
//Section : 2
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your weight and height ");
        double weight = scanner.nextDouble();
        double height = scanner.nextDouble();

        double BMI = weight / (height*height);

        System.out.printf("Your BMI is %.2f \n", BMI); 

        if (BMI >= 30) {
            System.out.println("Obesity");
        }

        else if  (BMI >=24.9) {
            System.out.println("Overweight");
        }

        else if  (BMI >=18.5) {
            System.out.println("Normal weight");
        }

        else {  
            System.out.println("Underweight");
        }

        scanner.close();
 }
}