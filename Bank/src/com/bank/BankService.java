package com.bank;

import java.util.Scanner;

import java.util.ArrayList;
import java.util.Random;

public class BankService {

	private ArrayList<Member> members = new ArrayList<>();
	private ArrayList<Account> accounts = new ArrayList<>();
	private Random random = new Random();
	private Scanner scanner;
	private static final double INTEREST_RATE = 0.03;
	// private double interestRate = 0.03; // 이자율 임의 설정
	
	public BankService(Scanner scanner) {
		this.scanner=scanner;
	}
	
	public boolean execute(int choice) {
		try {
			switch(choice) {
			case 1:
				System.out.println("이름");
				String memName = scanner.next();
				
				String phone;
				while(true) {
					System.out.println("전화번호를 입력해주세요 (예: 01012345678)");
					phone = scanner.next();
					if (phone.length()==11) {
						break;
					}
					System.out.println("전화번호는 11자리로 입력해주세요");
				}
				members.add(new Member(memName,phone));
				System.out.println("회원가입 완료!"+memName+"님 환영합니다");
				
				System.out.println("계좌 종류를 선택해주세요 : 1. 예금계좌 2. 입출금계좌 3. 대출계좌");
				int type = scanner.nextInt();
				
				String accountNumber = (random.nextInt(900)+100)+"-"+ (random.nextInt(900)+100)+"-"+ (random.nextInt(900)+100);
				System.out.println("생성된 계좌 번호: "+accountNumber);

				System.out.println("초기 잔액");
				int initBalance = scanner.nextInt();
				
					if (type==1) {
						accounts.add(new SavingsAccount(accountNumber,memName,initBalance, INTEREST_RATE));
					} 
					else if (type==2) {
						System.out.println("1회 출금 한도: ");
						int limit = scanner.nextInt();
						accounts.add(new CheckingAccount(accountNumber,memName,initBalance, limit));
					} 
					else if (type ==3) {
						System.out.println("대출 한도: ");
						int loanLimit = scanner.nextInt();
						accounts.add(new LoanAccount(accountNumber,memName,initBalance,loanLimit));
					}
					System.out.println(accounts.get(accounts.size()-1).getAccountType()+" 개설 완료!");
					break;
				
			case 3:
				printAccounts();
				System.out.println("계좌 번호 선택");
				int depIdx = scanner.nextInt();
				System.out.println("입금액");
				int depAmt = scanner.nextInt();
				((Transferable)accounts.get(depIdx)).deposit(depAmt);
				break;
				
			case 4:
				printAccounts();
				System.out.println("계좌 번호 선택");
				int witIdx = scanner.nextInt();
				System.out.println("출금액");
				int witAmt = scanner.nextInt();
				((Transferable)accounts.get(witIdx)).withdraw(witAmt);
				break;
				
			case 5:
				printAccounts();
				System.out.println("송금할 계좌 선택");
				int fromIdx = scanner.nextInt();
				System.out.println("받을 계좌 선택");
				int toIdx = scanner.nextInt();
				System.out.println("송금액: ");
				int trAmt = scanner.nextInt();
				((Transferable)accounts.get(fromIdx)).transfer(accounts.get(toIdx), trAmt);
				break;
				
			case 6:
				if (accounts.isEmpty()) {
					System.out.println("개설된 계좌가 없습니다");
					break;
				}
				for (Account acc:accounts) {
					System.out.println(acc);
				}
				break;
			
			case 7:
				for (Account acc: accounts) {
					if(acc instanceof SavingsAccount) {
					((SavingsAccount)acc).addInterest();
				}
			}
				break;
				
			case 8:
					System.out.println("이용해주셔서 감사합니다");
					return false;
			default:
				System.out.println("올바른 메뉴를 선택해주세요");
		}
	} catch (InsufficientBalanceException e) {
		System.out.println("잔액 부족: "+e.getMessage());
	} catch (NegativeAmountException e) {
		System.out.println("잘못된 금액 입력: "+e.getMessage());
	} catch (Exception e) {
		System.out.println("거래실패: "+e.getMessage());
	}
	return true;
	}
	
	private void printAccounts() {
	System.out.println("----계좌 목록----");
	for (int i=0; i<accounts.size();i++) {
		System.out.println(i+". "+ accounts.get(i));
	}
}
}
