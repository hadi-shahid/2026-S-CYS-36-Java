public class Account {
    private String number;
    private float amount;
    private Client ACholder;
    private static int count = 0;

    public Account() {
        count++;
        this.number = "A" + count;
    }

    public Account(String number, float amount, Client ACholder) {
        this.number = number;
        this.amount = amount;
        this.ACholder = ACholder;
        count++;
    }

    public Account(float amount, Client ACholder) {
        count++;
        this.number = "A" + count;
        this.amount = amount;
        this.ACholder = ACholder;
    }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }

    public Client getACholder() { return ACholder; }
    public void setACholder(Client ACholder) { this.ACholder = ACholder; }

    public static int getCount() { return count; }
    public static void setCount(int c) { count = c; }

    public float withdraw(float amt) {
        if (amt <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amt > amount) {
            System.out.println("Insufficient balance in account " + number + ".");
        } else {
            amount -= amt;
        }
        return amount;
    }

    public float deposit(float amt) {
        if (amt <= 0) {
            System.out.println("Invalid deposit amount.");
        } else {
            amount += amt;
        }
        return amount;
    }

    @Override
    public String toString() {
        String holder = (ACholder == null || ACholder.getPersonDetails() == null)
                ? "N/A" : ACholder.getPersonDetails().getName();
        return "Account No: " + number + ", Amount: " + amount + ", Holder: " + holder;
    }
}
