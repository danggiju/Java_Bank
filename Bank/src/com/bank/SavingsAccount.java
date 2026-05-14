package com.bank;

public class SavingsAccount extends Account implements Transferable {
    private double interestRate;

    public SavingsAccount(String accountNumber, String owner, int balance, double interestRate) {
        super(accountNumber, owner, balance);
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "예금계좌";
    }

    @Override
    public void deposit(int amount) throws NegativeAmountException {
        if (amount <= 0) {
            throw new NegativeAmountException("입금액은 0보다 커야해요! 입력값: " + amount);
        }
        setBalance(getBalance() + amount);
        System.out.println(amount + "원 입금 완료! 현재 잔액: " + getBalance() + "원");
    }

    @Override
    public void withdraw(int amount) throws NegativeAmountException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new NegativeAmountException("출금액은 0보다 커야해요! 입력값: " + amount);
        }
        if (amount > getBalance()) {
            throw new InsufficientBalanceException("잔액이 부족해요! 잔액: " + getBalance() + "원, 출금 요청: " + amount + "원");
        }
        setBalance(getBalance() - amount);
        System.out.println(amount + "원 출금 완료! 현재 잔액: " + getBalance() + "원");
    }

    @Override
    public void transfer(Account target, int amount) throws NegativeAmountException, InsufficientBalanceException {
        this.withdraw(amount);
        ((Transferable) target).deposit(amount);
        System.out.println(target.getOwner() + "님께 " + amount + "원 송금 완료!");
    }

    public void addInterest() throws NegativeAmountException {
        int interest = (int)(getBalance() * interestRate);
        System.out.println("이자 " + interest + "원 지급!");
        deposit(interest);
    }
}