
abstract class Upi {

    abstract void payMoney(int money);
    // variable in abstract class how to instantiate it
    // by creating object of child class

    int age = 0;
// concrete method
// how do i create concrete method in abstract class?
// by simply defining a method with a body in the abstract class
// is it allow in abstract class to have concrete method?
// yes abstract class can have concrete methods
// then why not in interface?
// because interface is meant to provide a contract for classes to implement, focusing on method signatures without implementation. Abstract classes, on the other hand, can provide both abstract methods (without body) and concrete methods (with body) to share common functionality among subclasses.

    void showMessage() {
        System.out.println("Payment in process...");
    }

}

class GooglePayUPI extends Upi {

    void payMoney(int money) {
        // System.out.println("Payment of " + money + " done using Google Pay");
        this.age = money;
        System.out.println("Payment done using Google Pay" + this.age);
    }
}

class Card extends Upi {

    void payMoney(int money) {

        this.age = money;
        System.out.println("Payment done using Card" + this.age);
    }
}

class AbstractExample {

    public static void main(String[] args) {

        Upi user = new GooglePayUPI();
        user.showMessage();
        user.payMoney(650);
        // System.out.println(result);

        Upi user1 = new Card();
        user1.showMessage();
        user1.payMoney(100);
        //  what is abstract class?
        // An abstract class is a class that cannot be instantiated on its own and may contain abstract methods (methods without a body) that must be implemented by subclasses.    \
        // why we use abstract class?
        // We use abstract classes to provide a common interface and shared functionality for related classes while enforcing certain methods to be implemented by the subclasses.  
        // it means its a blueprint for other classes.
        // can we use variables in abstract class?
        // Yes, abstract classes can have instance variables, just like regular classes. These variables can be used to store state information for the class and its subclasses.
        // how to declare abstract class?
        // To declare an abstract class in Java, use the 'abstract' keyword before the class
        //abstract class and interface difference?
        // An abstract class can have both abstract and concrete methods, while an interface can only have abstract methods (until Java 8, which introduced default and static methods in interfaces). Abstract classes can have instance variables, while interfaces cannot (they can only have constants). A class can extend only one abstract class but can implement multiple interfaces.  

    }
}
