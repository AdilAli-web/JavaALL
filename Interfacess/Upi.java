
import java.util.Scanner;

// what is interface in java? 
// // An interface in Java is a reference type, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types. Interfaces cannot contain instance fields or constructors. They are used to achieve abstraction and multiple inheritance in Java. A class can implement multiple interfaces, allowing for more flexible and modular code design.
// what is differnece between abstract class and interface?
// 1. Abstract Class can have instance variables and constructors, while Interface cannot have instance variables or constructors.
// 2. A class can extend only one Abstract Class, but it can implement multiple Interfaces.
// 3. Abstract Class can have concrete methods (methods with implementation), while Interface methods are abstract by default (until Java 8 introduced default methods).
// 4. Abstract Class can have access modifiers for methods and variables, while Interface methods are implicitly public.
// 5. Abstract Class is used when classes share a common base and behavior, while Interface is used to define a contract that multiple classes can implement.
interface UpiInterface {

    String upiId = "user@bank"; // public, static and final by default
    // double amount = 0; // public, static and final by default
    // double amounts = 0; // public, static and final by default
    // double result = amount - amounts; // public, static and final by default

    double sendMoney(double amount);  //same here

    double receiveMoney(double amount);
// why i cant create methods in interface with body?
// because interface is used to achieve abstraction and define a contract for classes to implement. It only contains method signatures without implementation. This allows different classes to implement the same interface in their own way, providing flexibility and promoting loose coupling in the code design.
// but default and static methods in interface can have body
// but why?
// because default and static methods were introduced in Java 8 to provide a way to add new methods to interfaces without breaking existing implementations. Default methods allow interfaces to have method implementations, which can be inherited by implementing classes. Static methods in interfaces can also have implementations and can be called without an instance of the implementing class.

    static void welcomeMessage() {
        System.out.println("Welcome to UPI Payment System");
    }

    default void showMessage() {
        System.out.println("Payment is processing...");
    }

    void leftMoney();
}

class Bank implements UpiInterface {

    private double sentMoney; // instance variable
    private double RecievedMoney; // instance variable

    public Bank() {
        System.out.println("constructor called");
    }

    void bankName() {
        System.out.println("This is bank class");
    }

    @Override
    public double sendMoney(double amount) {
        this.sentMoney = amount;
        System.out.println("Sending amount: " + amount + " from UPI ID: " + upiId);
        return amount;
    }

    @Override
    public double receiveMoney(double amount) {
        this.RecievedMoney = amount;
        System.out.println("Receiving amount: " + amount + " to UPI ID: " + upiId);
        return amount;
    }

    @Override
    public void leftMoney() {
        System.out.println("Left money in UPI ID: " + upiId + " is: " + (sentMoney - RecievedMoney));

    }

}

public class Upi {

    public static void main(String[] args) {
        UpiInterface b = new Bank();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount to send: ");
        double sendAmount = sc.nextDouble();
        System.out.println("Enter amount to receive: ");
        double receiveAmount = sc.nextDouble();
        b.sendMoney(sendAmount);
        b.receiveMoney(receiveAmount);
        b.leftMoney();
        b.showMessage();
        UpiInterface.welcomeMessage();

        // b.bankName(); // This line will cause a compile-time error // because bankName() is not part of UpiInterface so we cannot access it using UpiInterface reference
        // so how we do access it?
        Bank bank = new Bank();
        bank.bankName(); // Now we can access bankName() method
    }

}
