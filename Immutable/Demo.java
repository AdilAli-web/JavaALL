
public class Demo {

    public static void main(String[] args) {
        college college = new college("Lpu", "phagwara");
        Student stu = new Student("Adil", 101, 22, college);
        System.out.println(stu.getName());
        System.out.println(stu.getAge());
        System.out.println(stu.getRollNo());
// beacuse my class is immutable so i cant change the value of name,rollno as well as age. if i try to change the value of name then it will give me error because there is no setter method in my class and also my class is final so
// if i create class as final so other classes cannot inherit .
        // stu.name="adilali"; 
// but if other class is not final then we can change the value of name by using setter method but in immutable class we cannot change the value of name because there is no setter method in immutable class and also my class is final so other classes cannot inherit.

        System.out.println(stu.getCollege().getNameOfcollege());
        System.out.println(stu.getCollege().getNameOfAddress());

        // what if i change the value of college name 
        stu.getCollege().collegeName = "PPU";
        System.out.println(stu.getCollege().getNameOfcollege());
        // so as we can see that we can change the value of college name because there is no setter method in college class and also college class is not final so we can change the value of college name but we cannot change the value of name roll age beacuse student is our final.
        // but now from student we change the value of colege so we can say that our student class is not immutable because we can change the value of college name from 
        // student class so to make our student class immutable we have to make our college class also immutable by making it final and also by making all the fields of college class as final and also by providing only getter method in college class and also by providing constructor in college class to initialize the values of college name and college address.

    }
}

final class Student {

    private final String name;
    private final int rollNo;
    private final int age;
    final college college;

    public Student(String name, int rollNo, int age, college college) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.college = college;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getAge() {
        return age;
    }

    public college getCollege() {
        return college;
    }
}

class college {

    String collegeName;
    String collegeAddress;

    public college(String collegeName, String collegeAddress) {
        this.collegeName = collegeName;
        this.collegeAddress = collegeAddress;

    }

    public String getNameOfcollege() {
        return this.collegeName;
    }

    public String getNameOfAddress() {
        return this.collegeAddress;
    }

}
