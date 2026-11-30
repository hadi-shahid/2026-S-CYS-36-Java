import java.util.Scanner;

class Customer{
    int customer_Id;
    String Cus_Name;

    @Override
    public String toString() {
        return "Customer{ " +
                "customer_Id : " + customer_Id +
                ", Cus_Name :" + Cus_Name + '\'' +
                '}';
    }

    public Customer(int customer_Id, String cus_Name) {
        this.customer_Id = customer_Id;
        Cus_Name = cus_Name;
    }

}

class Products{
    int product_ID;
    String Pro_Name;
    int price;
    int quantity;

    @Override
    public String toString() {
        return "Products{ " +
                "product_ID=" + product_ID +
                ", Pro_Name='" + Pro_Name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }

    public Products(int product_ID, String pro_Name, int price, int quantity) {
        this.product_ID = product_ID;
        Pro_Name = pro_Name;
        this.price = price;
        this.quantity = quantity;
    }

    public int total(){
       int  t = price * quantity;
        return t;
    }
}

        public class Task1{
            static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the Customer ID : ");
                int Customer_Id = sc.nextInt();
                System.out.println("Enter the Customer Name : ");
                String Customer_Name = sc.nextLine();
                Customer cus = new Customer(,1"Hadi Shahid");
                Products pro = new Products(01,"Milk",10,4);
                Products p = new Products(02,"Bread",15,6);
                int T = pro.total();
                int t = p.total();
                int Y = T+t;
                System.out.println(cus);
                System.out.println(pro);
                System.out.println(p);
                System.out.println(Y);
            }
        }