package Amar;

public class JavaFirstProgram {
	
	//testing the instance variable
	static int x = 100;
	
	//Testing the local variable
	public static void localVariable() {
		int a = 10;
		System.out.println("The value of a is: " + a);
		System.out.println("The value of x is: " + x); // This will cause an error because x is an instance variable and cannot be accessed from a static method);
	}

	public static void main(String[] args) {
		
		JavaFirstProgram.localVariable();
		// TODO Auto-generated method stub
		System.out.println("Hello World");
		System.out.println("The value of x is: " + x);
		

	}

}
