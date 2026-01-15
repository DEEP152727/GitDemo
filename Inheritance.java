class Person {
    // instance variable
    String name;
    int age;
}

class Student extends Person {
    // instance variable
    float cgpa;
    int rollNo;

    // constructor
    Student(String name, int age, float cgpa, int rollNo) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        this.rollNo = rollNo;
        System.out.println("Called during object creation");
    }

    public void display() {
        System.out.println("Name is :" +name);
        System.out.println("Age is :" +age);
        System.out.println("Cgpa is :" +cgpa);
        System.out.println("Rollno is :" +rollNo);
    }
}

class Inheritance {
    public static void main(String[] args) {
        Student s = new Student("Deepak",15,9.3f,2795);
        s.display();
    }
}