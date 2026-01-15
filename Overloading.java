// class Calculate {
//    public void methodOne(String s) {
//         System.out.println("String version...");
//    }
//    public void methodOne(StringBuilder o) {
//         System.out.print("StringBuilder version...");
//    }
//    public void methodOne(Object o) {
//         System.out.println("object version..");
//    }
// }

// class Animal {}
// class Monkey extends Animal {
// }

// class AnimalApp {
//     public void m1(Animal a) {
//         System.out.println("Animal version");
//     }
//     public void m1(Monkey m) {
//         System.out.println("Monkey version..");
//     }
// }


class Demo {
    public void MethodOne(int i) {
        System.out.println("General method");
    }
    public void MethodOne(int... n) {
        System.out.println("var - args method");
    }
}


class Overloading {
    public static void main(String[] args) {
       Demo d = new Demo();
       d.MethodOne();
       d.MethodOne(3);
       d.MethodOne(3,4);
    }
}

