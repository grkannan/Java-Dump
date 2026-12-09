# 💰 MoneyBank

**MoneyBank** is a beginner-friendly Java console application that simulates everyday banking operations. Create a new account, log in as an existing customer, check a balance, move money, or send funds to another customer—all directly from the terminal.

## ✨ Features

- 🆕 Create a new customer account
- 🔐 Authenticate using a 10-digit account number
- 👥 Includes ready-to-use customer accounts
- 💵 Deposit and withdraw money
- 🔄 Transfer money between customers
- 🧾 View account details and current balance
- 🖥️ Interactive menu-driven terminal interface
- ⚠️ Input and insufficient-funds validation

## 🏦 Initial Customers

| Customer | Email | Account Number | Starting Balance |
|---|---|---|---:|
| Rakesh | rakesh@example.com | `1234567890` | 1000.0 |
| Priya | priya@example.com | `0987654321` | 1500.0 |
| Arjun | arjun@example.com | `1122334455` | 750.0 |

## 🚀 Run the Application

Compile and run the program from the project directory:

```powershell
javac MoneyBank.java
java MoneyBank
```

## 🎮 How to Use It

The opening menu lets you choose your path:

```text
1 -> New user
2 -> Existing user
3 -> Exit
```

After entering as an existing customer, use the account menu:

```text
1 -> Check balance
2 -> Deposit
3 -> Withdraw
4 -> Transfer
5 -> Account information
6 -> Logout
```

## 🔄 Example Workflow

1. Start the program.
2. Choose `2` and enter `1234567890`.
3. Select `2` to deposit money.
4. Select `4` to transfer funds to another account.
5. Select `1` to check the updated balance.

## 🧠 Project Logic

- New accounts begin with a balance of `0.0`.
- Account numbers are generated as unique 10-digit values.
- Authentication verifies both the number format and customer existence.
- Deposits accept positive amounts only.
- Withdrawals require sufficient account funds.
- Transfers deduct the sender's balance only after validation and credit the recipient.
- Customer lookup compares account numbers through the in-memory customer list.

## 🛠️ Technologies

- Java
- Java `Scanner` for terminal input
- Java `ArrayList` for in-memory customer storage

> All accounts and balances are stored temporarily in memory. Restarting the application resets the data.
