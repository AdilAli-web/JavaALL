// functional interface is an interface that contains only one abstract method.
// It can have multiple default and static methods.
// Functional interfaces are used as the basis for lambda expressions in Java.
// can we use without lambda expression? yes we can use it without lambda expression
// example of functional interface is Runnable, Callable, Comparator etc.
// annotation @FunctionalInterface is used to declare a functional interface.
// why we use functional interface? to achieve functional programming and to use lambda expressions.
// what is lambda expression? it is a short block of code which takes in parameters and returns a value.
// it is similar to method, but it does not need a name and can be implemented right in the body of a method.
// syntax of lambda expression: (parameters) -> expression or (parameters) -> { statements; }
// example of lambda expression: (int a, int b) -> a + b;

@FunctionalInterface
interface A {

    public int add(int a, int b);
}

// class B implements A {
//     @Override
//     public int add(int a, int b) {
//         return a + b;
//     }
public class Funtional {

    public static void main(String[] args) {
        // this is how we created object when we have class of functional interface without lambda expression
        // A obj=new B();
        // int result=obj.add(5,10);
        // System.out.println("The sum is: "+result);
        // now we will create object of functional interface with lambda expression
        A obj = (a, b) -> a + b;
        System.out.println("The sum is: " + obj.add(5, 10));

    }
}
