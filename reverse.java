
public class reverse {

    public static void main(String[] args) {
        // int number = 2025;
        //   int value;
        //   while (number > 0) {
        //       value = number % 10;
        //       System.out.print(value);
        //       number = number / 10;
        //   }
        //   System.out.println();
        // storing the reverse number 
        int number = 1234;
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            reversed = (reversed * 10) + digit;
            number /= 10;
        }
        System.out.println(reversed);
    }
}
