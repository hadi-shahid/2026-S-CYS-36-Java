import java.io.*;
import java.util.*;

public class Main {

    static List<Person> loadPeople(String file) {
        List<Person> people = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split(",");
                if (p.length < 3) continue;
                people.add(new Person(p[0].trim(), p[1].trim(), p[2].trim()));
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
        return people;
    }

    static void loadClients(String file, Bank bank, List<Person> people) {
        Map<String, Person> byCnic = new HashMap<>();
        for (Person p : people) byCnic.put(p.getCNIC(), p);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split(",");
                if (p.length < 2) continue;
                Person person = byCnic.get(p[1].trim());
                if (person == null) {
                    System.out.println("No person with CNIC " + p[1].trim() + " for client " + p[0].trim());
                    continue;
                }
                bank.addClient(new Client(p[0].trim(), person));
            }
        } catch (IOException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
    }

    static void loadAccounts(String file, Bank bank) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split(",");
                if (p.length < 3) continue;
                Client c = bank.searchClientById(p[2].trim());
                if (c == null) {
                    System.out.println("No client " + p[2].trim() + " for account " + p[0].trim());
                    continue;
                }
                bank.addAccount(p[0].trim(), Float.parseFloat(p[1].trim()), c);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not read " + file + ": " + e.getMessage());
        }
    }

    static void saveBank(Bank bank, String dir) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(dir + "/people_out.txt"))) {
            for (Client c : bank.getClList()) {
                Person p = c.getPersonDetails();
                pw.println(p.getName() + "," + p.getCNIC() + "," + p.getPhoneNo());
            }
        } catch (IOException e) { System.out.println("Save failed: " + e.getMessage()); }
        try (PrintWriter pw = new PrintWriter(new FileWriter(dir + "/clients_out.txt"))) {
            for (Client c : bank.getClList())
                pw.println(c.getId() + "," + c.getPersonDetails().getCNIC());
        } catch (IOException e) { System.out.println("Save failed: " + e.getMessage()); }
        try (PrintWriter pw = new PrintWriter(new FileWriter(dir + "/accounts_out.txt"))) {
            for (Account a : bank.getAcList())
                pw.println(a.getNumber() + "," + a.getAmount() + "," + a.getACholder().getId());
        } catch (IOException e) { System.out.println("Save failed: " + e.getMessage()); }
        System.out.println("Bank data saved to *_out.txt files in " + dir + "/");
    }

    public static void main(String[] args) {
        String dir = args.length > 0 ? args[0] : "data";

        Bank bank = new Bank("UET Bank");

        System.out.println("===== PART B: Loading data from files =====");
        List<Person> people = loadPeople(dir + "/people.txt");
        loadClients(dir + "/clients.txt", bank, people);
        loadAccounts(dir + "/accounts.txt", bank);
        System.out.println(bank);
        System.out.println("Total amount in bank: " + bank.totalAmount());

        System.out.println("\n     PART A: Testing functionality ");

        System.out.println("\n -- addClient / addAccount -- ");
        Client newClient = bank.addClient(new Person("Hadi Shahid", "35202-1234567-1", "0300-1112223"));
        Account newAcc = bank.addAccount("A100", 5000f, newClient);
        bank.addAccount("A101", 2500f, newClient);
        System.out.println(newClient);
        System.out.println(newAcc);

        System.out.println("-- searchAccount --");
        System.out.println(bank.searchAccount("A100"));
        System.out.println("Search A999: " + bank.searchAccount("A999"));

        System.out.println("\n-- searchCustomerDetail --");
        Client found = bank.searchCustomerDetail("35202-1234567-1");
        System.out.println(found);

        System.out.println("-- Account deposit / withdraw --");
        System.out.println("Deposit 1000 into A100 -> " + newAcc.deposit(1000f));
        System.out.println("Withdraw 500 from A100 -> " + newAcc.withdraw(500f));
        System.out.println("Withdraw 99999 from A100 -> " + newAcc.withdraw(99999f));

        System.out.println("\n-- Client deposit / withdraw / totalAmount --");
        System.out.println("Client deposit 200 to A101 -> " + newClient.deposit(200f, "A101"));
        System.out.println("Client withdraw 100 from A101 -> " + newClient.withdraw(100f, "A101"));
        System.out.println("Client total amount: " + newClient.totalAmount());

        System.out.println("\n-- Bank totalAmount --");
        System.out.println(bank.totalAmount());

        System.out.println("\n-- removeClient (accounts destroyed too) --");
        System.out.println("Removed " + newClient.getId() + ": " + bank.removeClient(newClient.getId()));
        System.out.println("A100 after removal: " + bank.searchAccount("A100"));
        System.out.println("Remove unknown client: " + bank.removeClient("C999"));
        System.out.println("Bank total now: " + bank.totalAmount());

        System.out.println("\n-- Association check: person survives bank closing --");
        Person survivor = newClient.getPersonDetails();
        bank = null;
        System.out.println("Client still exists: " + newClient.getPersonDetails().getName()
                + " (" + survivor.getCNIC() + ")");

        Bank b2 = new Bank("UET Bank");
        List<Person> ppl = loadPeople(dir + "/people.txt");
        loadClients(dir + "/clients.txt", b2, ppl);
        loadAccounts(dir + "/accounts.txt", b2);
        b2.searchAccount("A001").deposit(1500f);
        System.out.println();
        saveBank(b2, dir);
    }
}
