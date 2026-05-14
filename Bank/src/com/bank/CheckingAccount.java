package com.bank;

public class CheckingAccount extends Account implements Transferable{
	private int withdrawLimit;
	
	public CheckingAccount(String accountNumber, String owner, int balance, int withdrawLimit) {
		super(accountNumber,owner,balance);
		this.withdrawLimit=withdrawLimit;
	}
	
	@Override
	public String getAccountType() {
		return "입출금 계좌";
		
	}
	
	@Override
	public void deposit(int amount)throws NegativeAmountException{
		if (amount<=0) {
			throw new NegativeAmountException("입금액은 0보다 커야 해요 ㅠㅠ! 입력값: "+amount);
			
		}
		
		setBalance(getBalance()+amount);
		System.out.println(amount+"원 입금 완료! 현재 잔액: "+getBalance()+"원");
	}
	// 출금
	@Override
	public void withdraw(int amount) throws NegativeAmountException, InsufficientBalanceException {
		if (amount<=0) {
			throw new NegativeAmountException("입금액은 0보다 커야 해요 ㅠㅠ! 입력값: "+amount+"원");
		}
		if (amount>getBalance()) {
			throw new InsufficientBalanceException("잔액이 부족해요! 잔액: "+getBalance()+"원");
		}
		if (amount>withdrawLimit) {
			throw new InsufficientBalanceException("1회 출금 한도 초과! 한도: "+withdrawLimit+"원");
		}
		setBalance(getBalance()-amount);
		System.out.println(amount+"원 출금 완료! 현재 잔액: "+getBalance()+"원 출금 완료");
	}
	// 송금
	@Override
	public void transfer(Account target, int amount) throws NegativeAmountException, InsufficientBalanceException{
		this.withdraw(amount);
		((Transferable)target).deposit(amount);
		System.out.println(target.getOwner()+"님께 "+amount+"원 송금 완료");
	}

}
