
interface MyInterface {

    void display();

}
//  anonymous inner class are used to provide implementation of interface and abstract class and default class
// when we have to create class for one time use only
// we can create anonymous inner class by using new keyword followed by interface name or abstract class name
// and then provide implementation of methods
// we don't need to give name to the class
// why we need it?
// 1. to provide implementation of interface or abstract class
// 2. to reduce the code size
// 3. to improve readability of code

public class Anony {

    public static void main(String[] args) {
        MyInterface obj = new MyInterface() {
            public void display() {

                System.out.println("Hello from Anonymous Inner Class");

            }

        };

        obj.display();
    }
}
