abstract class User{
    String name;
    String email;
    abstract void login();
}
class Customer extends User{
    Product p = new Product();
    int Cus_id;
    void login(){
        System.out.println(name + " Login Successful");
        System.out.println(name);
        System.out.println(email);
    }
    void purchase_product(){
        System.out.println("Customer's Name : " + name);
        System.out.println("Customer's Email : "+ email);
        System.out.println("Customer's ID : "+ Cus_id);
        System.out.println("Product Name : "+ p.product_name);
        System.out.println("Prodct Price : "+ p.price);
    }
}
class Product{
    String product_name;
    int price;
}
public class Task4 {
    static void main(String[] args) {
        Customer c = new Customer();
        Product j = new Product();
        c.p = j;
        j.product_name = "Milk pack";
        j.price = 240;
        c.name = "Hadi Shahid";
        c.email = "mhadishahids@gmail.com";
        c.Cus_id = 2;
        c.login();
        c.purchase_product();
    }
}
