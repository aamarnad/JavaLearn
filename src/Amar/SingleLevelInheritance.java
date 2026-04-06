package Amar;

public class SingleLevelInheritance extends Dog {
	
	String name = "Animal";
	
	public static void main(String[] args) {
        // Create an instance of the Dog class
        Dog dog = new Dog();
        System.out.println("Name: " + dog.name); // This will print "Name: Animal" because the Dog class inherits the name variable from the SingleLevelInheritance class
        // Call the method from the Dog class
        dog.eat(); // This will call the eat method from the Dog class
        
	

}
	}
