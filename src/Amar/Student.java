package Amar;

class Student {

    int id;
    String name;

    // Constructor with two parameters
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Constructor with one parameter
    // This constructor initializes the name to "Unknown" if only the id is provided
    Student(int id) {
        this.id = id;
        this.name = "Unknown";
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Amar");
        Student s2 = new Student(2);

        s1.display(); // Output: ID: 1, Name: Amar
        s2.display(); // Output: ID: 2, Name: Unknown
    }
}