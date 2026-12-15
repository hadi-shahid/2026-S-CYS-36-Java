import java.util.ArrayList;
import java.util.List;

public class Client {
    private String id;
    private Person PersonDetails;
    private List<Account> AcList = new ArrayList<>();
    private static int count = 0;

    public Client() {
        count++;
        this.id = "C" + count;
    }

    public Client(Person personDetails) {
        count++;
        this.id = "C" + count;
        this.PersonDetails = personDetails;
    }

    public Client(String id, Person personDetails) {
        count++;
        this.id = id;
        this.PersonDetails = personDetails;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Person getPersonDetails() { return PersonDetails; }
    public void setPersonDetails(Person personDetails) { this.PersonDetails = personDetails; }

    public List<Account> getAcList() { return AcList; }
    public void setAcList(List<Account> acList) { this.AcList = acList; }

    public static int getCount() { return count; }
    public static void setCount(int c) { count = c; }

    public float totalAmount() {
        float total = 0;
        for (Account a : AcList) total += a.getAmount();
        return total;
    }

    private Account findAccount(String accNo) {
        for (Account a : AcList) {
            if (a.getNumber().equals(accNo)) return a;
        }
        return null;
    }

    public float withdraw(float amount, String accNo) {
        Account a = findAccount(accNo);
        if (a == null) {
            System.out.println("Account " + accNo + " not found for client " + id + ".");
            return -1;
        }
        return a.withdraw(amount);
    }

    public float deposit(float amount, String accNo) {
        Account a = findAccount(accNo);
        if (a == null) {
            System.out.println("Account " + accNo + " not found for client " + id + ".");
            return -1;
        }
        return a.deposit(amount);
    }

    public void addAccount(Account a) {
        if (a != null && !AcList.contains(a)) {
            AcList.add(a);
            if (a.getACholder() == null) a.setACholder(this);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Client ID: ").append(id).append("\n");
        sb.append("  ").append(PersonDetails).append("\n");
        if (AcList.isEmpty()) {
            sb.append("  No accounts.\n");
        } else {
            for (Account a : AcList) {
                sb.append("  Account ID: ").append(a.getNumber())
                        .append(", Amount: ").append(a.getAmount()).append("\n");
            }
        }
        return sb.toString();
    }
}
