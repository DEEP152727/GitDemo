// interface ICalculator {
//     // public abstract
//     void add(int a,int b);
//     void sub(int a,int b);
//     void mul(int a,int b);
//     void div(int a,int b);
// }
 
// class CalculatorIm implements ICalculator {
//     public void add(int a,int b) {
//         System.out.println("add =" +(a+b));
//     }
//     public void sub(int a,int b) {
//         System.out.println("sub =" +(a-b));
//     }
//     public void mul(int a,int b) {
//         System.out.println("multiplication =" +(a*b));
//     }
//     public void div(int a,int b) {
//         System.out.println("Division =" +(a/b));
//     }
// }

// class Interface {
//     public static void main(String[] args) {
//         // Loose coupling : polymorphism
//         ICalculator c = new CalculatorIm();
//         c.add(4,5);
//         c.sub(4,5);
//         c.mul(4,5);
//         c.div(5,5);
//     }
// }

// interface ICalculator {
//     // public abstract
//     void add(int a,int b);
//     void sub(int a,int b);
// }

// class  IAdvCalculator {
//     public void mul(int a,int b) {
//         System.out.println("multiplication =" +(a*b));
//     }
//     public void div(int a,int b) {
//         System.out.println("Division =" +(a/b));
//     }
// }
 
// class CalculatorIm extends IAdvCalculator implements ICalculator {
//     public void add(int a,int b) {
//         System.out.println("add =" +(a+b));
//     }
//     public void sub(int a,int b) {
//         System.out.println("sub =" +(a-b));
//     } 
// }

// class Interface {
//     public static void main(String[] args) {
//         // Loose coupling : polymorphism
//         CalculatorIm c = new CalculatorIm();
//         c.add(4,5);
//         c.sub(4,5);
//         c.mul(4,5);
//         c.div(5,5);
//     }
// }

// interface ICalculator {
//     // public abstract
//     void add(int a,int b);
//     void sub(int a,int b);
// }
 
//  interface IAdvCalculator extends ICalculator {
//     void mul(int a,int b);
//     void div(int a,int b);
//  }

// class CalculatorIm implements IAdvCalculator {
//     public void add(int a,int b) {
//         System.out.println("add =" +(a+b));
//     }
//     public void sub(int a,int b) {
//         System.out.println("sub =" +(a-b));
//     }
//     public void mul(int a,int b) {
//         System.out.println("multiplication =" +(a*b));
//     }
//     public void div(int a,int b) {
//         System.out.println("Division =" +(a/b));
//     }
// }

// class Interface {
//     public static void main(String[] args) {
//         // Loose coupling : polymorphism
//         IAdvCalculator c = new CalculatorIm();
//         c.add(4,5);
//         c.sub(4,5);
//         c.mul(4,5);
//         c.div(5,5);
//     }
// }


interface v {
    // public static final
    int a = 5;
}


public class Interface {
    public static void main(String[] args) {
        int a = 8;
        System.out.println(a);
        System.out.println(v.a);
    }
}