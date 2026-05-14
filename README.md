# 🏦 Java 객체지향 콘솔 은행 미니 프로젝트

Java의 핵심 객체지향(OOP) 원칙과 예외 처리, 인터페이스 설계를 실제 은행 시스템에 적용하여 학습하고 증명하기 위해 제작된 프로젝트입니다.

---

## 📌 프로젝트 개요 (Overview)

이 프로젝트는 화려함보단 **기본에 충실**하여, 현업 개발에서 중요하게 다루어지는 **설계의 명확성**과 **코드의 안정성**을 확보하는 데 중점을 두었습니다.

- **객체지향 설계 (OOP)**: `Account` 추상 클래스를 이용한 상속, `Transferable` 인터페이스를 통한 역할과 구현의 분리
- **인터페이스 활용**: `deposit()` / `withdraw()` / `transfer()`를 `Transferable`로 규격화하여 다형성 구현
- **안정적인 예외 처리**: 사용자 정의 예외(`InsufficientBalanceException`, `NegativeAmountException`)로 비즈니스 오류를 핵심 로직과 분리

---

## 🛠️ 주요 기술 스택 (Tech Stack)

| 항목            | 내용                                                                 |
| --------------- | -------------------------------------------------------------------- |
| Language        | Java                                                                 |
| Core Concepts   | OOP (Inheritance, Abstraction, Interface), Custom Exception Handling |
| Data Structure  | ArrayList                                                            |
| IDE             | Eclipse                                                              |
| Version Control | Git, GitHub                                                          |

---

## 📁 패키지 구조

```
com.bank
├── Main.java                          # 진입점, 메뉴 출력
├── BankService.java                   # 핵심 비즈니스 로직 처리
├── BankUI.java                        # UI 출력 담당
│
├── Account.java                       # 추상 클래스 (계좌 공통 속성)
├── SavingsAccount.java                # 예금계좌 (이자 지급 기능)
├── CheckingAccount.java               # 입출금계좌 (1회 출금 한도)
├── LoanAccount.java                   # 대출계좌 (대출 한도 관리)
│
├── Member.java                        # 회원 정보
├── Transferable.java                  # 입금/출금/송금 인터페이스
│
├── InsufficientBalanceException.java  # 잔액 부족 예외
└── NegativeAmountException.java       # 음수 금액 입력 예외
```

---

## ⚙️ 주요 기능

| 메뉴         | 기능                                               |
| ------------ | -------------------------------------------------- |
| 1. 회원가입  | 이름, 전화번호(11자리 검증) 입력 후 계좌 동시 개설 |
| 3. 입금      | 선택한 계좌에 금액 입금                            |
| 4. 출금      | 선택한 계좌에서 금액 출금 (한도 및 잔액 검증)      |
| 5. 송금      | 계좌 간 금액 이체                                  |
| 6. 잔액조회  | 전체 계좌 목록 및 잔액 출력                        |
| 7. 이자 지급 | 예금계좌(`SavingsAccount`)에 이자율 3% 자동 적용   |
| 8. 종료      | 프로그램 종료                                      |

---

## 🏗️ 핵심 설계

### 1. Account를 추상 클래스로 만든 이유

`Account`에는 `accountNumber`, `owner`, `balance` 같은 **필드(데이터)** 가 있습니다. 세 계좌 타입이 이 데이터를 공통으로 물려받아야 하기 때문에 추상 클래스로 만들었습니다.

만약 인터페이스로 만들었다면, 인터페이스는 필드를 가질 수 없어서 `SavingsAccount`, `CheckingAccount`, `LoanAccount` 각자가 `accountNumber`, `balance` 등을 **중복으로 선언**해야 하는 문제가 생깁니다. 추상 클래스로 한 번만 선언해두면 자식들이 `super()`로 바로 물려받을 수 있습니다.

```
Account (추상 클래스) — 공통 데이터를 물려주는 역할
├── accountNumber, owner, balance (공통 필드)
├── getAccountType() — abstract (자식이 반드시 구현)
│
├── SavingsAccount   implements Transferable  → 예금계좌, 이자 지급
├── CheckingAccount  implements Transferable  → 입출금계좌, 출금 한도
└── LoanAccount      implements Transferable  → 대출계좌, 대출 한도
```

### 2. Transferable을 인터페이스로 만든 이유

`Transferable`에는 필드 없이 `deposit()`, `withdraw()`, `transfer()` **메서드만** 있습니다. 물려줄 데이터가 없고 "이 행동을 반드시 구현해라"는 규칙만 강제하면 되므로 인터페이스로 만들었습니다.

또한 자바는 `extends`(추상 클래스 상속)를 하나만 할 수 있습니다. 세 계좌가 이미 `Account`를 `extends`하고 있기 때문에, 입출금 규칙은 인터페이스로 분리해야 함께 사용할 수 있었습니다.

```java
// extends는 하나만 가능, implements는 여러 개 가능
class SavingsAccount extends Account implements Transferable  // ✅
```

`BankService`에서는 계좌 타입에 상관없이 `(Transferable)` 캐스팅 하나로 모든 계좌를 동일하게 처리할 수 있어, 새로운 계좌 종류가 추가되어도 `BankService` 로직을 수정하지 않아도 됩니다.

### 3. 예외 처리 설계 (단일 책임 원칙, SRP)

각 계좌 클래스는 비즈니스 규칙을 검사하고 `throw`로 예외를 **알리는** 역할만 하고, `BankService`는 `catch`로 받아 사용자에게 메시지를 **보여주는** 역할만 합니다.

| 상황                              | 예외 클래스                    | 발생 위치 → 처리 위치                        |
| --------------------------------- | ------------------------------ | -------------------------------------------- |
| 음수 입력 (0 이하 금액)           | `NegativeAmountException`      | 각 계좌 클래스 `throw` → `BankService` catch |
| 잔액 부족                         | `InsufficientBalanceException` | 각 계좌 클래스 `throw` → `BankService` catch |
| 한도 초과 (출금 한도 / 대출 한도) | `InsufficientBalanceException` | 각 계좌 클래스 `throw` → `BankService` catch |
| 그 외 예상치 못한 오류            | `Exception`                    | — → `BankService` catch 후 "거래실패" 출력   |

### 4. 계좌 종류별 특수 규칙

| 계좌              | 특수 규칙                                                        |
| ----------------- | ---------------------------------------------------------------- |
| `SavingsAccount`  | 이자율 3% 적용, `addInterest()`로 이자 지급                      |
| `CheckingAccount` | `withdrawLimit` 초과 출금 시 `InsufficientBalanceException` 발생 |
| `LoanAccount`     | `loanLimit` 기반 잔여 대출 한도 계산, 한도 초과 시 예외 발생     |

---

## 🧩 트러블슈팅 (Troubleshooting)

| 문제                                                                                  | 해결 방법                                                                                                            |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- |
| 송금 화면에서 보내는 계좌(fromBox)와 받는 계좌(toBox)에 동일한 계좌가 중복으로 표시됨 | `fromBox`에서 계좌 선택 시 선택된 계좌를 `toBox` 목록에서 제외하고, 실제 계좌 인덱스를 별도로 저장하는 방식으로 처리 |
| `LoanAccount` 잔여 대출 한도 계산 오류 (잔액이 양수일 때도 잘못된 한도 계산)          | `Math.min(0, getBalance())`로 이미 빌린 금액만 추출 후 잔여 한도 산출                                                |

---

## 📊 클래스 다이어그램 (Class Diagram)

![클래스 다이어그램](images/class.png)

---

## 🖥️ 실행 화면 (Test Cases)

### Test Case 1 — 회원가입 및 계좌 개설

> 이름, 전화번호 입력 → 계좌 종류 선택 → 랜덤 계좌번호 자동 생성

![회원가입](images/register.gif)

### Test Case 2 — 정상 입금 / 출금

> 금액 입력 → 잔액 업데이트 출력

![입출금](images/deposit_withdraw.gif)

### Test Case 3 — 잔액 부족 테스트

> 잔액 초과 출금 시도 → `[잔액 부족]` 메시지 출력

![잔액부족](images/insufficient_balance.gif)

### Test Case 4 — 음수 금액 입력 테스트

> 0 이하 금액 입력 시 → `[잘못된 금액 입력]` 메시지 출력

![음수입력](images/negative_amount.gif)

### Test Case 5 — 입출금계좌 한도 초과 테스트

> 잔액이 충분해도 1회 출금 한도 초과 시도 → `[한도 초과]` 메시지 출력
> _(같은 `withdraw()`지만 `CheckingAccount`는 한도 규칙이 추가로 적용됨)_

![입출금한도](images/checking_limit.gif)

### Test Case 6 — 대출계좌 정상 대출 테스트

> 잔액 0원 상태에서 한도 내 대출 시도 → 정상 처리

![대출정상](images/loan_normal.gif)

### Test Case 7 — 대출계좌 한도 초과 테스트

> 대출 한도 초과 시도 → `[한도 초과]` 메시지 출력

![대출한도](images/loan_limit.gif)
