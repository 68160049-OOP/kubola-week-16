abstract class Account3 {
    protected String name;
    protected double amount;

    Account3(String name, double amount) {
        this.name = name;
        setAmount(amount);
    }

    void deposit(double amount){
        this.amount += amount;
    }

    String getName(){
        return name;
    }

    double getAmount(){
        return amount;
    }

    void setAmount(double amount) {
        this.amount = amount;
    }

    public abstract void computeInterest();
}