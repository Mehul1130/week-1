package firstprogram;
import java.util.Scanner;
public class calcusingifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number : ");
		double a = sc.nextDouble();
		
		System.out.println("Enter operator (+ , - , / , *)");
		char operator = sc.next().charAt(0);
		
		System.out.println("Enter second number : ");
		double b = sc.nextDouble();
		
		double result = 0;
		
		if(operator == '+') {
			result = a+b ;
		}
		else if(operator == '-') {
			result = a-b ;
		}
		else if(operator == '*') {
			result = a*b;
		}
		else if(operator == '/') {
			if(b!= 0) {
				result = a/b ;
			}
			else {
				System.out.println("Cannot divide by zero");
			}
			
		}
		else {
			System.out.println("Invalid operator");
		}
		System.out.println("Result :" + result);
		sc.close();
	}

}
