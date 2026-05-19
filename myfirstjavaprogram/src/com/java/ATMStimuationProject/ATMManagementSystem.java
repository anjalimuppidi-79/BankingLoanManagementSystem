// ==========================================
// FILE: ATMManagementSystem.java
// MAIN CLASS
// ==========================================

package com.java.ATMStimuationProject;

import java.util.Scanner;

public class ATMManagementSystem {

	static Scanner sc = new Scanner(System.in);

	// ================= USER AUTHENTICATION =================
	public static User authenticateUser(User[] users, long accNo, int pin) {

		for (User user : users) {

			if (user.getAccNum() == accNo && user.getPin() == pin) {

				return user;
			}
		}

		return null;
	}

	// ================= MAIN METHOD =================
	public static void main(String[] args) {

		// ================= USER DATA =================
		User[] users = new User[5];

		users[0] = new User(12345, "Advith", 9989, 10000);
		users[1] = new User(56784, "Vihan", 8765, 40000);
		users[2] = new User(34789, "Ajay", 9356, 100000);
		users[3] = new User(16527, "Aravind", 9321, 120000);
		users[4] = new User(97129, "Mohan", 7991, 50000);

		System.out.println("\n========== ATM MACHINE ==========");

		// ================= LOGIN =================
		System.out.println("Enter Account Number:");
		long accNo = sc.nextLong();

		System.out.println("Enter PIN:");
		int pin = sc.nextInt();

		User currentUser = authenticateUser(users, accNo, pin);

		// ================= LOGIN VALIDATION =================
		if (currentUser != null) {

			System.out.println("\nLogin Successful");
			System.out.println("Welcome " + currentUser.getName());

			ATMOperations atm = new ATMOperations(currentUser);

			int choice;

			do {

				// ================= MENU =================
				System.out.println("\n========== ATM MENU ==========");
				System.out.println("1. Deposit");
				System.out.println("2. Withdraw");
				System.out.println("3. Check Balance");
				System.out.println("4. Change PIN");
				System.out.println("5. Exit");

				System.out.println("Enter Your Choice:");
				choice = sc.nextInt();

				switch (choice) {

				// ================= DEPOSIT =================
				case 1:

					System.out.println("Enter Amount To Deposit:");
					double depositAmount = sc.nextDouble();

					atm.deposit(depositAmount);

					break;

				// ================= WITHDRAW =================
				case 2:

					System.out.println("Enter Amount To Withdraw:");
					double withdrawAmount = sc.nextDouble();

					atm.withdraw(withdrawAmount);

					break;

				// ================= CHECK BALANCE =================
				case 3:

					atm.checkBalance();

					break;

				// ================= PIN CHANGE =================
				case 4:

					System.out.println("Enter Old PIN:");
					int oldPin = sc.nextInt();

					System.out.println("Enter New PIN:");
					int newPin = sc.nextInt();

					atm.pinChange(oldPin, newPin);

					break;

				// ================= EXIT =================
				case 5:

					System.out.println("Thank You For Using ATM");
					break;

				// ================= INVALID =================
				default:

					System.out.println("Invalid Choice");
				}

			} while (choice != 5);

		} else {

			System.out.println("Invalid Credentials");
		}

		sc.close();
	}
}