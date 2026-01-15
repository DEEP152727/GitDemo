// class Calculate {

//     public void sum(int n1,int n2) {
//         // local varible
//         int result = n1 + n2;
//         System.out.println("The sum :" +result);
//     }
// }

// class Variable {
//     public static void main(String[] args) {
//         Calculate c = new Calculate();
//         c.sum(4,5);
//     } 
// }

class Loan {
    static float rateOfInterest = 9.4f;
}

class Variable {
    public static void main(String[] args) {
        System.out.println("Rate of interest :" + Loan.rateOfInterest);
        System.out.println("Rate of interest :" + new Loan().rateOfInterest);
    }
}
