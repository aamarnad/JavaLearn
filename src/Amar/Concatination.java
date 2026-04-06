package Amar;

public class Concatination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String firstName = "Amarnath";
		String lastName = "Reddy";
		int age = 25;

		// Concatenation of strings using + operator
		String fullName = firstName + " " + lastName; // space is added between first name and last name
		System.out.println("Full Name: " + fullName);

		// Concatenation of string and integer using + operator
		String nameAndAge = fullName + " is " + age + " years old.";
		System.out.println(nameAndAge);

	}

}
