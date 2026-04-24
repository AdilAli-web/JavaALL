
public class Demo2 {

    public static void main(String[] args) {
        college college = new college("Lpu", "phagwara");
        Student stu = new Student("Adil", 101, 22, college);
        System.out.println(stu.getName());
        System.out.println(stu.getAge());
        System.out.println(stu.getRollNo());
        System.out.println(stu.getCollege().getNameOfcollege());
        System.out.println(stu.getCollege().getNameOfAddress());
        stu.getCollege().collegeName = "PPU";
        System.out.println(stu.getCollege().getNameOfcollege());
        // now we cant assign the value of college name because in student class we are creating new object of college class and we are assigning the value of college name to that object so when we change the value of college name from student class then it will not change the value of college name in college class because in student class we are creating new object of college class and we are assigning the value of college name to that object so when we change the value of college name from student class then it will not change the value of college name in college class because in student class we are creating new object of college class and we are assigning the value of college name to that object so when we change the value of college name from student class then it will not change the value of college name in college class because in student class we are creating new object of college class and we are assigning the value of college name to that object so when we change the value of 
    }
}

// immutable 
final class Student {

    private final String name;
    private final int rollNo;
    private final int age;
    final college college;

    public Student(String name, int rollNo, int age, college college) {
        this.name = name;
        this.rollNo = rollNo;
        this.age = age;
        this.college = new college(college.collegeName, college.collegeAddress);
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
        return new college(this.college.collegeName, this.college.collegeAddress);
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
