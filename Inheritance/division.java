
class division extends multi {

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }

    @Override
    public int add(int a, int b) {
        return a - b;  // overriding add method from parent class addsub

        // return super.add(a, b);  // whats happening here : calling parent class method using super keyword
        // so why we use @oveerride annotation : to inform the compiler that we are overriding a method from parent class
        // Example of overriding: adds 1 to the result
        // what is overriding : when a child class has a method with same name as parent class method its called method overriding
        // how we can call parent class method in child class when we have overridden it : using super keyword like super.methodname()
    }
}
