
package com.java.ATMStimuationProject;

public class User {

	private long accNum;
	private String name;
	private int pin;
	private double balance;

	// ================= DEFAULT CONSTRUCTOR =================
	public User() {

	}

	// ================= PARAMETERIZED CONSTRUCTOR =================
	public User(long accNum, String name, int pin, double balance) {

		this.accNum = accNum;
		this.name = name;
		this.pin = pin;
		this.balance = balance;
	}

	// ================= GETTERS AND SETTERS =================

	public long getAccNum() {
		return accNum;
	}

	public void setAccNum(long accNum) {
		this.accNum = accNum;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
}