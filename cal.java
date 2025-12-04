
class Cli {

    double add(double a, double b) {
        return a + b;
    }

    public class cal {

        public static void main(String[] args) {

            Cli cli = new Cli();
            // double result = calculator.add(5.0, 3.0);
            // System.out.println("The sum is: " + result);
            System.out.println(cli.add(5.0, 3.0));

        }

    }
}
