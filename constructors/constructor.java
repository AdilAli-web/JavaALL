
class A {

    A() {
        super();
        System.out.println("Class A Default Constructor called");
    }

    public A(int a) {
        super();
        System.out.println("Class A Constructor called" + " " + a);
    }
}

class Con extends A {
// default constructor whenever we create object of class Con it will call this constructor automatically 

    Con() {
        super(10); // calling parent class constructor who has parameter
        System.out.println("Constructor called");
    }
//  this is parameterized constructor we should call it explicitly by passing arguments 

    Con(int a, String b) {
        // super(5); // calling parent class constructor
        this(); // calling current class default constructor con() then con will call a cause of  super()
        // whats happening here is first con(int a, String b) will call con() then con() will call A() because of super()
        // 
        System.out.println("Constructor with parameter called: " + a + " " + b);
    }
}

public class constructor {

    public static void main(String[] args) {
        Con obj = new Con(10, "Hello");
        // +++++++++++++++++++++++++++++++++++++++++
        // what is constructor?
        // constructor is a special method which is used to initialize object
        // constructor name should be same as class name
        // constructor does not have return type
        // constructor is called automatically when we create object of class
        // Con obj2 = new Con(); // this will call default constructor 
        // super keyword is used to call parent class constructor 
        // this keyword is used to call current class constructor
        // super and this should be the first statement in constructor even if we don't write it compiler will add it automatically
        // if we don't define any constructor compiler will add default constructor automatically
        // if we define any constructor compiler will not add default constructor
        // super() is used to call parent class constructor
        // super(param1, param2) is used to call parent class constructor with parameters
        // super means call the constructor of parent class
        // this() is used to call current class constructor

    }
}
