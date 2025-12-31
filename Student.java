public class Student {
    
    String name = "Spongebob"; 
    int age;
    double gpa;
    boolean isEnrolled;

    // so if we want every student to have unique identifiers let's create a constructor!
    Student(String name, int age, double gpa) {
        this.name = name; // this is pretty much student1 = to the name we recieve etc... 
        this.age = age; // this refers to the object we are currently constructoing
        this.gpa = gpa;
        this.isEnrolled = true; 
    }

    void study() {
        System.out.println(this.name + " is studying");
    }
 }
