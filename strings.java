
public class strings {

    public static void main(String[] args) {
        String str = "Hello, World!";
// +++++++++++++++++++++++++++++++++++++++++++++++++++++++
        //  whats happening here? 
        //  as we know strings are immutable in java so when we do str = str + " Welcome to Java programming.";
        //  a new string object is created in the heap memory
        //  and the reference of str is updated to point to the new string object
        // str = str + " Welcome to Java programming.";
        // System.out.println(str);
// +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        // some methods of string class in java
        // System.out.println(str.charAt(7));
        // System.out.println("Original String: " + str);
        // System.out.println("Length of String: " + str.length());
        // System.out.println("Uppercase String: " + str.toUpperCase());
        // System.out.println("Substring (0,5): " + str.substring(0, 5));
// +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
        // string buffer we use for mutable strings in java
        // it does not create a new object in heap memory rather it modifies the existing object
        StringBuffer strBuffer = new StringBuffer("Hello, World!");
        strBuffer.append(" Welcome to Java programming.");
        System.out.println(strBuffer.toString());
        //  they are are multiple methods in string buffer class like insert, delete, replace, reverse etc.
        // and also string builder class is there which is similar to string buffer but it is not synchronized
        // this type of classes are used when we need to make multiple modifications to a string 
        // and it is more safe and efficient to use string buffer or string builder rather than string class
    }
}
