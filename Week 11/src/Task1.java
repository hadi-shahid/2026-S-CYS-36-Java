class A{
    String name = "Hadi Shahid";
}
class B{
    A a = new A();
    void display(){
        System.out.println(a.name);
    }
}
public class Task1{
    static void main(String[] args) {
       // A a1 = new A();
        B b = new B();
        b.display();
       // b.a = a1;
    }
}