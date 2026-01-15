// class Parent {
//     public void property() {
//         System.out.println("land,golden");
//     }
//     public void mary() {
//         System.out.println("Relative Girls");
//     }
// }

// class Children extends Parent {
//     public void mary() {
//         System.out.println("Someone else");
//     }
// }


// class Plane {
//     public void takeoff() {
//         System.out.println("Plane takeoff");
//     }
//     public void fly()  {
//         System.out.println("Plane is flying");
//     }
//     public void land() {
//         System.out.println("Plane is landing");
//     }
// }

// class CargoPlane extends Plane {
//     public void takeoff() {
//         System.out.println("Cargo-Plane takeoff");
//     }
//     public void fly()  {
//         System.out.println("Cargo-Plane is flying");
//     }
//     public void land() {
//         System.out.println("Cargo-Plane is landing");
//     }
// }

// class FighterPlane extends Plane {
//     public void takeoff() {
//         System.out.println("Figher-Plane takeoff");
//     }
//     public void fly()  {
//         System.out.println("Figher-Plane is flying");
//     }
//     public void land() {
//         System.out.println("Fighter-Plane is landing");
//     }    
// }

// class PassengerPlane extends Plane {
//     public void takeoff() {
//         System.out.println("Passenger-Plane takeoff");
//     }
//     public void fly()  {
//         System.out.println("Passenger-Plane is flying");
//     }
//     public void land() {
//         System.out.println("Passenger-Plane is landing");
//     }
// }

// class Airport {
//     public void allow(Plane p) {
//         p.takeoff();
//         p.fly();
//         p.land();
//         System.out.println();
//     }
// }


// class Animals {
//     public void eat() {
//         System.out.println("Animals are eating");
//     }
//     public void sleep() {
//         System.out.println("Animals are sleeping");
//     }
// }

// class Deer extends Animals {
//     public void eat() {
//         System.out.println("Deer is eating-glass");
//     }
//     public void sleep() {
//         System.out.println("Deer is sleeping");
//     }
// }

// class Leopard extends Animals {
//     public void eat() {
//         System.out.println("leopard is eating-human");
//     }
//     public void sleep() {
//         System.out.println("Leopard are sleeping");
//     }
// }

// class Forest {
//     public void behaviour(Animals a) {
//         a.eat();
//         a.sleep();
//         System.out.println();
//     }
// }
abstract class Parent {
    
    abstract  void methodOne();
}

class Children extends Parent {
     void methodOne() {
        System.out.println("hello from children...");
}
}

class Overriding {
    public static void main() {
        Parent p1 = new Children();
        p1.methodOne();
    }
}