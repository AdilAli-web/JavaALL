
class Y {

    String hel = "hello";
    int age = 10;

    void display() {
        System.out.println(hel);
    }

    public int Age() {
        return this.age;
        // why we use  this keyword here? 
        // Answer: The this keyword is used to refer to the current object's instance variable.
        // It helps to distinguish between instance variables and parameters or local variables with the same name.
    }

}

public class cls {

    public static void main(String[] args) {
        Y y = new Y();
        y.display();
        int result = y.Age();
        System.out.println("Hello, World!" + result);
    }
}
