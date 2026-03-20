class SavingAccount3 extends Account3 {
    SavingAccount3(double amount) {
        super("saving", amount);
    }

    @Override
    public void computeInterest() {
        this.amount += (this.amount * 0.01);
    }
}