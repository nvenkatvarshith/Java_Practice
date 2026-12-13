import java.util.List;

public class Java1 {
    public static void main(String[] args){
        System.out.println("Hello World");
        Student s = new Student("varshith",123);
        Student s1 = new Student("venkat varsith",1233);
        Student s2 = new Student("Nunna Venkat Varshith",1234);
        s.print_details();
        s2.print_details();
        System.out.println(Student.total_students);
    }
}


class Movie{
    String title;
    int duration;
    List<String> genres;

    String topGenre(){
        return genres.getFirst();
    }
}

class Student{
    //static variables
    static int total_students;
    static String school;

    //non-static variables
    String name;
    int rollNo;

    public Student(String name, int rollNo){
        this.name = name;
        this.rollNo = rollNo;
        Student.total_students++;
        Student.school = "CVR College of Engineering";
    }

    public void print_details(){
        String label;
        label = "Student";
        System.out.println(label + " Name: "+ name +" Roll No: "+rollNo+" School: " + Student.school);
    }

}