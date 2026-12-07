class A {
    String n = "Hadi ";
    void name() {
        System.out.println(n);
    }
}
class B extends A{
    String name = "Shahid";
        void name(){
            System.out.println(name);
        }
}
class C extends B{
    void father(){
        System.out.println("Shahid Latif");
    }
}

public class Task1{
    static void main(String[] args) {
        A a = new A();
        B b = new B();
        C c = new C();
        System.out.println(b.n);
        System.out.println(b.name);
    }
}