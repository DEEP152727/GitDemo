// abstract class Plane {
//     public abstract void takeoff();
//     public abstract void land();
//     public abstract void fly();
// }

// class CargoPlane extends Plane {
//     public void takeoff() {
//         System.out.println("CargoPlane is taking-off...");
//     }
//     public void land() {
//         System.out.println("CargoPlane is landing...");
//     }
//     public void fly() {
//         System.out.println("CaroPlane is flying...");
//     }
// }

// class PassengerPlane extends Plane {
//     public void takeoff() {
//         System.out.println("PassengerPlane is taking-off...");
//     }
//     public void land() {
//         System.out.println("PassengerPlane is landing...");
//     }
//     public void fly() {
//         System.out.println("PassengerPlane is flying...");
//     }
// }

// class FigherPlane extends Plane {
//     public void takeoff() {
//         System.out.println("fighterPlane is taking-off...");
//     }
//     public void land() {
//         System.out.println("fighterPlane is landing...");
//     }
//     public void fly() {
//         System.out.println("fighterPlane is flying...");
//     }
// }

// class Airport {
//     public void allowPlane(Plane ref) {
//         ref.fly();
//         ref.land();
//         ref.takeoff();
//         System.out.println();
//     }
// }

// abstract class Person {
//     String name;
//     int age;

//     Person(String name, int age) {
//         this.name = name;
//         this.age = age;
//     }
// }

// class Student extends Person {
//     float cgpa ;

//     Student(String name, int age, float cgpa) {
//         super(name,age);
//         this.cgpa = cgpa ;
//     }

//     public void display() {
//         System.out.println("Name = "+name);
//         System.out.println("Age = "+age);
//         System.out.println("cgpa = "+cgpa);
//     }
// }

abstract class Birds {
    public abstract void eat();
    public abstract void fly();
}

class Sparrow extends Birds {
    public void eat() {
        System.out.println("Sparrow eats gain and chocolate");
    }
    public void fly() {
        System.out.println("sparrowfly @very high...");
    }
}

class Crow extends Birds {
    public void eat() {
        System.out.println("crow  eat samosa");
    }
    public void fly() {
        System.out.println("crow fly @very medium...");
    }
}

abstract class Eagel extends Birds {
    public abstract void eat();
    public void fly() {
        System.out.println("fly @very very high...");
    }
}

class SperpentEagel extends Eagel {
    public void eat() {
        System.out.println("Sperpent Eagel eats snakes");
    }
}

class GoldenEagel extends Eagel {
    public void eat() {
        System.out.println("Golden eagel catches prey over the ocean...");
    }
}

class Forest {
    public void action(Birds ref) {
        ref.eat();
        ref.fly();
        System.out.println();
    }
}

class Abstract {
    public static void main(String[] args) {
         Forest f = new Forest();
         f.action(new Sparrow());
         f.action(new SperpentEagel());
         f.action(new GoldenEagel());
         f.action(new Crow());
    }
}