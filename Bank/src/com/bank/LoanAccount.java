package com.bank;

public class LoanAccount extends Account implements Transferable {
	
	private int loanLimit;
	
	public LoanAccount(String accountNumber, String owner, int balance, int loanLimit) {
		super (accountNumber, owner, balance);
		this.loanLimit=loanLimit;
	}
	@Override
	public String getAccountType() {
		return "대출계좌";
	}
	
	@Override
	public void deposit(int amount) throws NegativeAmountException {
		if (amount<=0) {
			throw new NegativeAmountException("상환액은 0보다 커야해요! 입력값: "+amount);
		}
		setBalance(getBalance()+amount);
		System.out.println(amount+"원 상환 완료! 현재 잔액: "+getBalance()+"원");
	}
	@Override
	public void withdraw(int amount) throws NegativeAmountException, InsufficientBalanceException {
		if (amount<=0) {
			throw new NegativeAmountException ("대출액은 0보다 커야해요! 입력값: "+amount);
		}
		
		int borrowed = Math.min(0, getBalance()); // 잔액이 양수면 0을 가져오고 음수면 잔액을 가져옴
		int remaining = loanLimit+borrowed; // 남은한도 = 전체한도 + 빌린돈
		
		if(amount>remaining) {
			throw new InsufficientBalanceException ("대출 한도 초과! 남은 한도: "+remaining+"원");
			}
		setBalance(getBalance()-amount);
		System.out.println(amount+"원 대출 완료! 현재 잔액: "+getBalance()+"원");
		}
	
	@Override
	public void transfer(Account target,int amount) throws NegativeAmountException, InsufficientBalanceException{
		this.withdraw(amount);
		((Transferable)target).deposit(amount);
		System.out.println(target.getOwner()+"님께 "+amount+"원 송금 완료!");
	}
	}
		

	


