import java.util.ArrayList;
import java.util.List;

public class Bank {
    private String name;
    private List<Client> ClList = new ArrayList<>();
    private List<Account> AcList = new ArrayList<>();

    public Bank() { }

    public Bank(String name) { this.name = name; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Client> getClList() { return ClList; }
    public void setClList(List<Client> clList) { this.ClList = clList; }

    public List<Account> getAcList() { return AcList; }
    public void setAcList(List<Account> acList) { this.AcList = acList; }

    public Client addClient(Person p) {
        Client c = new Client(p);
        ClList.add(c);
        return c;
    }

    public Client addClient(Client c) {
        if (c != null && !ClList.contains(c)) ClList.add(c);
        return c;
    }

    public Account addAccount(String id, float amount, Client c) {
        if (c == null || !ClList.contains(c)) {
            System.out.println("Client is not registered with " + name + ".");
            return null;
        }
        if (searchAccount(id) != null) {
            System.out.println("Account " + id + " already exists.");
            return null;
        }
        Account a = new Account(id, amount, c);
        AcList.add(a);
        c.addAccount(a);
        return a;
    }

    public Account searchAccount(String id) {
        for (Account a : AcList) {
            if (a.getNumber().equals(id)) return a;
        }
        return null;
    }

    public Client searchClientById(String id) {
        for (Client c : ClList) {
            if (c.getId().equals(id)) return c;
        }
        return null;
    }

    public Boolean removeClient(String id) {
        Client c = searchClientById(id);
        if (c == null) return false;
        List<Account> toRemove = new ArrayList<>();
        for (Account a : AcList) {
            if (a.getACholder() == c) toRemove.add(a);
        }
        AcList.removeAll(toRemove);
        c.getAcList().removeAll(toRemove);
        ClList.remove(c);
        return true;
    }

    public float totalAmount() {
        float total = 0;
        for (Account a : AcList) total += a.getAmount();
        return total;
    }

    public Client searchCustomerDetail(String CNIC) {
        for (Client c : ClList) {
            if (c.getPersonDetails() != null && CNIC.equals(c.getPersonDetails().getCNIC())) return c;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Bank: " + name + "\n");
        sb.append("Clients: ").append(ClList.size())
                .append(", Accounts: ").append(AcList.size()).append("\n");
        for (Client c : ClList) sb.append(c);
        return sb.toString();
    }
}
