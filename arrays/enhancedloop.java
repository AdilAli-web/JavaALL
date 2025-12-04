
class studensts {

    String name;
    int age;
    int marks;

}

public class enhancedloop {

    public static void main(String[] args) {

        studensts s1 = new studensts();
        s1.name = "rahul";
        s1.age = 23;
        s1.marks = 78;
        studensts s2 = new studensts();
        s2.name = "soni";
        s2.age = 22;
        s2.marks = 88;
        studensts s3 = new studensts();
        s3.name = "ram";
        s3.age = 24;
        s3.marks = 68;

        System.out.println(s1.name + " : " + s1.age + " marks :  " + s1.marks);
        studensts arr[] = {s1, s2, s3};
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i].name + " : " + arr[i].age + " marks :  " + arr[i].marks);
        // }

        // enhanced for loop
        for (studensts s : arr) {
            System.out.println(s.name + " : " + s.age + " marks :  " + s.marks);
        }
        // it iterates the array elements directly one by one 
    }
}
