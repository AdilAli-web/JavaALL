
class Outer {

    private int data = 30;//instance variable
// inner class is member of outer class 
// why we use inner class ?
//1. It is used to access the members of outer class including private data members.
//2. It is used to logically group classes that are only used in one place.
//3. It increases encapsulation.
//4. It leads to more readable and maintainable code.

    class Inner {//inner class

        void msg() {
            System.out.println("data is " + data);
        }

    }
}

public class Iner {

    public static void main(String[] args) {

        Outer outer = new Outer();//creating outer class instance

        Outer.Inner inner = outer.new Inner();//creating inner class instance

        inner.msg();

    }
}
