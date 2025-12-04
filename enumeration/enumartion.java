
enum status {
    ACTIVE(200),
    INACTIVE(404),
    PENDING(102);

    int code;

    status(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

}

public class enumartion {

    public static void main(String[] args) {
        // what is enumaration in java?
        // Enumeration is a special data type in Java that enables a variable to be a set of predefined constants.
        // The variable must be equal to one of the values that have been predefined for it.
        // Common examples include days of the week, months of the year, directions (NORTH, SOUTH, EAST, WEST), etc.
        // Enums are used to represent a fixed set of constants in a type-safe manner.
        // They improve code readability and maintainability by providing meaningful names for constant values.
        // Enums can have fields, methods, and constructors, allowing for more complex behavior than simple constants.
        // Enums can be used in switch statements, making code more concise and easier to understand.
        // how to access enum values and their associated data?
        // You can access enum values using the enum name followed by a dot and the specific constant name.
        // You can also use the values() method to get an array of all enum constants and
        // iterate through them to access their associated data.

        status s[];
        for (int i = 0; i < status.values().length; i++) {
            s = status.values();
            System.out.println("Status: " + s[i] + ", Code: " + s[i].getCode());
        }

    }
}
