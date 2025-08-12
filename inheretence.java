/*SINGLE INHERETENCE */
/* 
class A{
    void display() {
        System.out.println("This is Class A");
    }
}

public class inheretence{
    public static void main(String[] args) {
        A o = new A();
        o.display();
    }
}
    */

// MULTILEVEL INHERETENCE

/* 
class A{
    void display() {
        System.out.println("This is Class A");
    }
}

class B extends A{
    void display1(){
        System.out.println("This is Class B");
    }
}

class C extends B{
    void display2(){
        System.out.println("This is Class C");
    }
}

public class inheretence {
    public static void main(String[] args) {
        C o = new C();
        o.display();
        o.display2();
        B o1 = new B();
        o1.display();
        o1.display1();
    }
} */

// HIERARCHICAL INHERETENCE 

class A{
    void display() {
        System.out.println("This is Class A");
    }
}
class B extends A{
    void display1(){
        System.out.println("This is Class B");
    }
}

class C extends A{
    void display2(){
        System.out.println("This is Class C");
    }
}

public class inheretence {
    public static void main(String[] args) {
        C o = new C();
        o.display2();
        o.display();
        B o1 = new B();
        o1.display1();
        o1.display();
    }
}