public class Savings_Account {
    public double balance;
    public double interest = 0.01;
    public String name;

    public void displayCustomer(){
        System.out.println("Customer: " + name);
        System.out.println("Balance: " + balance);
    }
}
