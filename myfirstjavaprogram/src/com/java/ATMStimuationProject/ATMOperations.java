// ==========================================
// FILE: ATMOperations.java
// IMPLEMENTATION CLASS
// ==========================================

package com.java.ATMStimuationProject;

public class ATMOperations implements ATM {

	User user;

	// ================= CONSTRUCTOR =================
	public ATMOperations(User user) {
		this.user = user;
	}

	// ================= DEPOSIT =================
	@Override
	public void deposit(double amount) {

		if (amount <= 0) {

			System.out.println("Invalid Deposit Amount");
			return;
		}

		user.setBalance(user.getBalance() + amount);

		System.out.println("Amount Deposited Successfully");
		System.out.println("Updated Balance: ₹" + user.getBalance());
	}

	// ================= WITHDRAW =================
	@Override
	public void withdraw(double amount) {

		if (amount <= 0) {

			System.out.println("Invalid Withdrawal Amount");
			return;
		}

		if (amount > user.getBalance()) {

			System.out.println("Insufficient Balance");
			return;
		}

		user.setBalance(user.getBalance() - amount);

		System.out.println("Please Collect Your Cash");
		System.out.println("Remaining Balance: ₹" + user.getBalance());
	}

	// ================= CHECK BALANCE =================
	@Override
	public void checkBalance() {

		System.out.println("Current Balance: ₹" + user.getBalance());
	}

	// ================= CHANGE PIN =================
	@Override
	public void pinChange(int oldPin, int newPin) {

		if (user.getPin() != oldPin) {

			System.out.println("Incorrect Old PIN");
			return;
		}

		if (String.valueOf(newPin).length() != 4) {

			System.out.println("PIN Must Be 4 Digits");
			return;
		}

		user.setPin(newPin);

		System.out.println("PIN Changed Successfully");
	}
}