
public class mains {

    public static void main(String[] args) {
        division obj = new division();
        // Using methods from Addsub and multi classes this is how inheritance works you can call parent class methods in child class object
        // you can create multiple levels of inheritance as well like grandchild class can access parent and grandparent class methods
        int addition = obj.add(5, 3);
        int subtraction = obj.sub(10, 4);
        int multiplication = obj.multiply(6, 7);
        int division = obj.divide(20, 4);
        int add = obj.add(2, 3);
        System.out.println("Addition using overridden method: " + add);
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);
        System.out.println("divison: " + division);
    }
}
