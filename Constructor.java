class Employee {
    int empId;
    String EmpName;

    Employee() {
        System.out.println("constructor is called by object....");
    }
}

class Constructor {
    public static void main(String[] args) {
        Employee e = new Employee();
    }
}