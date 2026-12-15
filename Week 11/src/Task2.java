class C{
    String name = "Hadi";
    int roll = 36;
    String CNIC = "3520135616621";
    String Dpt = "Comp. Engineering";
}
class D extends C{
    void display(){
        System.out.println("I am student of UET Lahore");
    }
}
public class Task2 {
    static void main(String[] args) {
        D d = new D();
        System.out.println(d.name);
        System.out.println(d.roll);
        System.out.println(d.CNIC);
        System.out.println(d.Dpt);
        d.display();
    }
}
