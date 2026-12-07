class Student{
   String name = "Hadi Shahid";
    void stu(){
        System.out.println(name);
    }
}
class Uni extends Student{
        String Uni = "UET Lahore";
        int roll = 36;
        void uni(){
            System.out.println(Uni);
            System.out.println(roll);
        }

}
class Semester extends Uni{
    String sem = "2nd";
    String grade = "Grade A";
    void info(){
        System.out.println(sem);
        System.out.println(grade);
    }
        }
public class Task2 {
    static void main(String[] args) {
        Student s = new Student();
        Uni u = new Uni();
        Semester sy = new Semester();
        sy.stu();
        sy.uni();
        sy.info();
    }
}
