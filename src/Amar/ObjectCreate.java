package Amar;

public class ObjectCreate {
	
	String name = "John";
	int age = 30;
	
	public void perosonname() {
        System.out.println("Name: " + name);
        
    }

	public void personage() {
        System.out.println("Age: " + age);
        
    }

	public static void main(String[] args) {
		// Create an object of the class
		ObjectCreate person = new ObjectCreate();
		person.perosonname();
		person.personage();
	}

}
