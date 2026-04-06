package Amar;

public class Excercise {
	
	private String title;
	private String author;
	private static int totalbooks = 0;
	
	public Excercise(String title, String author) {
        this.title = title;
        this.author = author;
        totalbooks++;
    }
	
	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}

	public static int getTotalBooks() {
		return totalbooks;
	}
	
	public static void main(String[] args) {
		Excercise book1 = new Excercise("The Great Gatsby", "F. Scott Fitzgerald");
		Excercise book2 = new Excercise("To Kill a Mockingbird", "Harper Lee");
		
		System.out.println("Book 1: " + book1.getTitle() + " by " + book1.getAuthor());
		System.out.println("Book 2: " + book2.getTitle() + " by " + book2.getAuthor());
		System.out.println("Total books created: " + Excercise.getTotalBooks());
	}
	
}
