package com.bank;

public abstract class Account {
	private String accountNumber; // 계좌번호
	private String owner; // 예금주
	private int balance; // 잔액
	
	public Account(String accountNumber, String owner, int balance) {
		this.accountNumber=accountNumber;
		this.owner=owner;
		this.balance=balance;
	}
	
	public String getAccountNumber() {return accountNumber;}
	public String getOwner() {return owner;}
	public int getBalance() {return balance;}
	
	protected void setBalance(int balance) {
		this.balance=balance;
	}
	
	public abstract String getAccountType(); // abstract: 자식클래스들이 반드시 구현해야함
	
	@Override
	public String toString() { // 객체를 문자열로 바꿔줌
		return String.format("[%s] %s | 예금주: %s | 잔액: %,d원",
				getAccountType(),accountNumber,owner,balance);
	}
	
}
