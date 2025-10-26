public class Account {

    private String id;
    private String name;
    private int balance = 0;

    public Account() {
    }

    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
      return balance+= amount;
    }

    public int debit(int amount) {
        if (amount > balance) {
            System.out.println("sorry you cannot withdraw this amount of money you don’t have enough balance");
            return balance;
        } else {
            return balance -= amount;
        }
    }

    public int transferTo(Account another, int amount) {
        if (amount > balance) {
            System.out.println("Sorry transfer failed, you do not have enough balance");
        } else {
            balance -= amount;
            another.balance =another.balance + amount;
        }
        return balance;
    }

    public String toString() {
        return "Account id: " + id + "\nAccount owner name: " + name + "\nBalance:" + balance;
    }

}
