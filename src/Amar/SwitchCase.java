package Amar;

public class SwitchCase {

	public static void main(String[] args) {
		int day = 3;
// it can be used with byte, short, char, int, String and enum types
		// In this example, we are using an int variable to represent the day of the week, where 1 is Monday and 7 is Sunday.
		switch (day) {
		case 1 -> System.out.println("Monday");
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default -> System.out.println("Invalid day");
		}
		
		// suggegest another example of switch case
		String fruit = "Apple";
		switch (fruit) {
		case "Apple" -> System.out.println("It's an apple");	
		case "Banana" -> System.out.println("It's a banana");
		case "Orange" -> System.out.println("It's an orange");
		default -> System.out.println("Unknown fruit");
		}
		
		// suggest some logical operators in switch case
		int number = 10;
		switch (number) {
		case 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 -> System.out.println("Single digit number");
		case 10, 11, 12, 13, 14, 15, 16, 17, 18, 19 -> System.out.println("Two digit number");
		default -> System.out.println("Number is greater than 19");
		
		}
		
		// suggest example with yield statement in switch case
		int month = 2;
		String monthName = switch (month) {
		case 1 -> "January";
		case 2 -> "February";
		
		case 3 -> "March";
		case 4 -> "April";
		case 5 -> "May";
		case 6 -> "June";
		case 7 -> "July";
		case 8 -> "August";
		case 9 -> "September";
		case 10 -> "October";
		case 11 -> "November";
		case 12 -> "December";
		default -> "Invalid month";
		
		};
		}
	}


