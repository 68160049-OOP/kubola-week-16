class CheckingAccount3 extends Account3 {
    CheckingAccount3(double amount){
        super("checking", amount);
    }

    void withdraw(double amount) {
        setAmount(getAmount() - amount);
    }

    @Override
    public void computeInterest() {
        this.amount += (this.amount * 0.005);
    }
}