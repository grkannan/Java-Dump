/*
 User Objective: This class is used to store the money of the user.
  User{
    "name" : "Rakesh",
    "email" : "rakesh@example.com",
    "accountNumber" : "1234567890",
    "balance" : 1000.0
 }

    1. Money bank class should have the following attributes:
    - name (String)
    - email (String)
    - accountNumber (String)
    - balance (double)

    2. Money bank class should have the following methods:
    - deposit(double amount): Adds the specified amount to the balance.
    - withdraw(double amount): Subtracts the specified amount from the balance if sufficient funds are
        available.
    - transfer(MoneyBank recipient, double amount): Transfers the specified amount to another MoneyBank
        account if sufficient funds are available.
    - checkBalance(): Displays the current balance.
    - displayAccountInfo(): Displays the account holder's name, email, account number, and balance.
    - authenticate(String accountNumber): Validates the account number format (must be 10 digits).
    - authenticate(String accountNumber, String[] accountNumbers): Validates the account number against a list of valid account numbers.
    - findCustomer(ArrayList<MoneyBank> customers, String accountNumber): Searches for a customer in the list by account number and returns the corresponding MoneyBank object if found, or null if not found.
    - generateAccountNumber(ArrayList<MoneyBank> customers): Generates a unique 10-digit account number that is not already in use by any existing customer.
    - readAmount(Scanner scanner): Reads a valid double amount from the user input.
    - main(String[] args): The main method that provides a menu-driven interface for users to create new accounts, authenticate existing accounts, and perform various banking operations such as deposit, withdrawal, transfer, and checking balance.
    
*/

import java.util.ArrayList;
import java.util.Scanner;

/* Algorithms:
   1. New account:
      - Read the customer name and email.
      - Generate a unique 10-digit account number.
      - Create a MoneyBank object with balance 0.0.
      - Add the new account to the customer list.

   2. Existing account authentication:
      - Read the 10-digit account number.
      - Verify it contains exactly 10 digits.
      - Search the customer list for a matching account number.
      - Allow account operations if found; otherwise reject login.

   3. Deposit:
      - Read the amount.
      - If the amount is greater than 0, add it to the balance.

   4. Withdrawal:
      - Read the amount.
      - If the amount is positive and within the balance, subtract it.

   5. Transfer:
      - Find the recipient using the account number.
      - If valid, subtract the amount from the sender and add it to the recipient.

   6. Customer search:
      - Compare the account number with each customer's account number.
      - Return the first match or null if no match exists.
*/

public class MoneyBank{
    public String name;
    public String email;
    public String accountNumber;
    public double balance;

    public MoneyBank(String name, String email, String accountNumber, double balance){
        this.name = name;
        this.email = email;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }   
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void displayAccountInfo() {
        
        System.out.println("\tAccount Information");
        System.out.println("Account Holder: " + name);
        System.out.println("Email: " + email);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void withdraw(double amount) {
               
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public void transfer(MoneyBank recipient, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            recipient.deposit(amount);
            System.out.println("Transferred: " + amount + " to " + recipient.getName());
        } else {
            System.out.println("Invalid transfer amount.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public static boolean authenticate(String accountNumber) {
        return accountNumber != null && accountNumber.matches("\\d{10}");
    }

    public static boolean authenticate(String accountNumber, String[] accountNumbers) {
        if (!authenticate(accountNumber) || accountNumbers == null) {
            return false;
        }

        for (String validAccountNumber : accountNumbers) {
            if (accountNumber.equals(validAccountNumber)) {
                return true;
            }
        }
        return false;
    }

    public static MoneyBank findCustomer(ArrayList<MoneyBank> customers, String accountNumber) {
        for (MoneyBank customer : customers) {
            if (customer.getAccountNumber().equals(accountNumber)) {
                return customer;
            }
        }
        return null;
    }

    private static String generateAccountNumber(ArrayList<MoneyBank> customers) {
        long accountNumber = 1000000000L;
        while (findCustomer(customers, String.valueOf(accountNumber)) != null) {
            accountNumber++;
        }
        return String.valueOf(accountNumber);
    }

    private static double readAmount(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid amount:");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<MoneyBank> customers = new ArrayList<>();
        customers.add(new MoneyBank("Rakesh", "rakesh@example.com", "1234567890", 1000.0));
        customers.add(new MoneyBank("Priya", "priya@example.com", "0987654321", 1500.0));
        customers.add(new MoneyBank("Arjun", "arjun@example.com", "1122334455", 750.0));

        while (true) {
            System.out.println("\n========== Money Bank ==========");
            System.out.println("1 -> New user");
            System.out.println("2 -> Existing user");
            System.out.println("3 -> Exit");
            System.out.print("Choose an option: ");

            int choice;
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter 1, 2, or 3: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 3) {
                System.out.println("Thank you for using Money Bank.");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter email: ");
                String email = scanner.nextLine();

                String accountNumber = generateAccountNumber(customers);
                MoneyBank newCustomer = new MoneyBank(name, email, accountNumber, 0.0);
                customers.add(newCustomer);

                System.out.println("Account created successfully!");
                newCustomer.displayAccountInfo();

            } else if (choice == 2) {
                System.out.print("Enter your 10-digit account number: ");
                String accountNumber = scanner.nextLine();

                if (!authenticate(accountNumber)) {
                    System.out.println("Authentication failed: account number must contain exactly 10 digits.");
                    continue;
                }

                MoneyBank userAccount = findCustomer(customers, accountNumber);
                if (userAccount == null) {
                    System.out.println("Authentication failed: account not found.");
                    continue;
                }

                System.out.println("Authentication successful. Welcome, " + userAccount.getName() + "!");

                boolean loggedIn = true;
                while (loggedIn) {
                    System.out.println("\n1 -> Check balance");
                    System.out.println("2 -> Deposit");
                    System.out.println("3 -> Withdraw");
                    System.out.println("4 -> Transfer");
                    System.out.println("5 -> Account information");
                    System.out.println("6 -> Logout");
                    System.out.print("Choose an option: ");

                    int accountChoice;
                    while (!scanner.hasNextInt()) {
                        System.out.print("Please enter a valid option: ");
                        scanner.next();
                    }
                    accountChoice = scanner.nextInt();

                    switch (accountChoice) {
                        case 1:
                            userAccount.checkBalance();
                            break;
                        case 2:
                            System.out.print("Enter deposit amount: ");
                            userAccount.deposit(readAmount(scanner));
                            break;
                        case 3:
                            System.out.print("Enter withdrawal amount: ");
                            userAccount.withdraw(readAmount(scanner));
                            break;
                        case 4:
                            System.out.print("Enter recipient account number: ");
                            scanner.nextLine();
                            String recipientNumber = scanner.nextLine();
                            MoneyBank recipient = findCustomer(customers, recipientNumber);
                            if (recipient == null) {
                                System.out.println("Recipient account not found.");
                            } else {
                                System.out.print("Enter transfer amount: ");
                                userAccount.transfer(recipient, readAmount(scanner));
                            }
                            break;
                        case 5:
                            userAccount.displayAccountInfo();
                            break;
                        case 6:
                            loggedIn = false;
                            System.out.println("Logged out.");
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }
                }
            } else {
                System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}
