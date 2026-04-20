import java.util.Scanner;

// Parent class Account
class Account {
    protected int acc_no;
    protected double balance;

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter account number:");
        acc_no = scanner.nextInt();
        System.out.println("Enter balance:");
        balance = scanner.nextDouble();
    }

    public void disp() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Balance: " + balance);
    }
}

// Subclass Person inheriting from Account
class Person extends Account {
    private String name;
    private long aadhar_no;

    @Override
    public void disp() {
        super.disp(); // Call parent's disp() method
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter name:");
        name = scanner.nextLine();
        System.out.println("Enter Aadhar number:");
        aadhar_no = scanner.nextLong();
        System.out.println("Name: " + name);
        System.out.println("Aadhar Number: " + aadhar_no);
    }
}

public class q4 {
    public static void main(String[] args) {
        Person[] persons = new Person[3]; // Array to store details of three persons

        // Input details for each person
        for (int i = 0; i < persons.length; i++) {
            System.out.println("Enter details for Person " + (i + 1) + ":");
            persons[i] = new Person();
            persons[i].input(); // Input account details
            persons[i].disp(); // Display account and person details
        }
    }
}