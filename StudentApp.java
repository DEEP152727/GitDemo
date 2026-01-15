class Student {
    // data security
    private int rollNo;
    private String name;

    // Setter 
    public void setName(String name) {
        this.name = name;
    }

    public void setRollno(int rollNo) {
        this.rollNo = rollNo;
    }

    // Getter 
    public String getName() {
        return name;
    }

    public int getRollno() {
        return rollNo;
    }
}

class StudentApp {
    public static void main(String [] args) {
        Student s1 = new Student();

        // calling setter method
        s1.setName("Deepak");


        // calling getter 
        System.out.println("Name : " + s1.getName() );
    }
}


