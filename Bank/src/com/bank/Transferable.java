package com.bank;

public interface Transferable {
	void deposit(int amount) throws NegativeAmountException;
	void withdraw(int amount) throws Exception;
	void transfer(Account target, int amount) throws Exception;

}
