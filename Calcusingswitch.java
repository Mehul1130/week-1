package firstprogram;
import java.util.Scanner;
public class Calcusingswitch {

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
		
		switch(operator){
		
		case '+' :
			result = a+b;
			break;
		
		case '-' :
			result = a-b;
			break;
			
		case '*' :
			result = a*b;
			break;
			
		case '/' :
			if(b!=0) {
				result = a/b;
			}
			else {
				System.out.println("Cannot dividev by 0 ");
			}
			break;
			
			default :
				System.out.println("Invalid operator");
				return ;
		}
		System.out.println("Result :" + result);
		sc.close();
	}

}
