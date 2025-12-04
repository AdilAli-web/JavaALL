
public class Except {

    public static void main(String[] args) {
        // int a = 12;
        // int b = 3;
        // int arr[] = new int[5];

        // // a = a / b;  runtime error
        // // System.out.println(a); never executes 
        // try {
        //     a = a / b;
        //     /// if we get the first error in this statement then it will not goes for the scnd one.
        //     System.out.println(arr[0]);
        //     System.out.println(arr[5]);
        // } catch (ArithmeticException e) {
        //     System.out.println("you cannot divide with 0 " + e);
        // } catch (ArrayIndexOutOfBoundsException e) {
        //     System.out.println("the error occur in array cause of " + e);
        // } catch (Exception e) {
        //     System.out.println("we dont know the exception thats why use it "
        //             + e
        //     );
        // }
        // // it will print cause we are using exception case other wise it will stop at runtime error it will not continue ahead 
        // System.out.println(a);
//  pyramid printing by using for loop
        int n = 5;
        for (int i = 1; i <= n; i++) {

            for (int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
