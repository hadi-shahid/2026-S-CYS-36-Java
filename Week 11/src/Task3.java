
abstract class A1{
    abstract void name();
    abstract void age();
    String Name;
    int age;
}
class B1 extends A1{
    void name(){
        System.out.println("Hadi");
    }

    void age(){
    System.out.println("17");
    }
}
class C1 extends B1{
    void name(){
        System.out.println("Shahid");
    }
    void age(){
        System.out.println("59");
    }
}
public class Task3 {
    static void main(String[] args) {
        B1 t = new B1();
        C1 y = new C1();
        t.name();
        y.name();
        t.age();
        y.age();
    }
}


