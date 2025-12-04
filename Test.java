
import java.util.Scanner;

class Test {

    public static void main(String[] args) {
        // int a = 10;
        // int b = 20;
        // int result = a < b && b < a ? a : b;
        // System.out.println("Result: " + result);
        // // System.out.println("Value of a: " + a);

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Input the year: ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Cost price : ");
        int cp = sc.nextInt();
        System.out.println("Enter a selling price : ");
        int sp = sc.nextInt();

        if (sp > cp) {
            System.out.println("You are in profit of " + (sp - cp));
        } else if (cp > sp) {
            System.out.println("You are in loss of " + (cp - sp));
        } else {
            System.out.println("No profit no loss");
        }

    }

}
