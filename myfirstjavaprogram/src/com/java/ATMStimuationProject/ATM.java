package com.java.ATMStimuationProject;

public interface ATM {

	void deposit(double amount);

	void withdraw(double amount);

	void checkBalance();

	void pinChange(int oldPin, int newPin);

}
