package com.bank;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		BankService service = new BankService(scanner);
		
		while (true) {
			System.out.println("==========");
			System.out.println("1. 회원가입");
			System.out.println("2. 계좌 개설");
			System.out.println("3. 입금");
			System.out.println("4. 출금");
			System.out.println("5. 송금");
			System.out.println("6. 잔액조회");
			System.out.println("7. 이자 지급");
			System.out.println("8. 종료");
			System.out.println("메뉴 선택");
			
			int choice = scanner.nextInt();
			
			if (!service.execute(choice)) {
				scanner.close();
				break;
			}

	}

}
}
