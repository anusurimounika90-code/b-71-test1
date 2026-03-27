package com.javaintro;


public class Bank {

	int accountNumber;
	String accountHolderName;
	int balance;
	static String branch;
	static String bankName;
	void display() {
		System.out.println("account Number"+accountNumber);
		System.out.println("account HolderName"+ accountHolderName);
		System.out.println("balance"+balance);
		System.out.println("bank Name:"+bankName);
		System.out.println("branch"+branch);
		
	}

	public static void main(String[] args) {
		System.out.println("main method started!");
		System.out.println("Branch:carimnagar");
		System.out.println("Bank name:HDFC");
		Bank sbi=new Bank();
		sbi.accountNumber=12345;
		sbi.accountHolderName="Mounika";
		sbi.balance=3000;
		System.out.println(sbi.accountNumber);
		System.out.println(sbi.accountHolderName);
		System.out.println(sbi.balance);
		System.out.println("main method ended!");
		Bank sbi1=new Bank();
		sbi1.accountNumber=45678;
		sbi1.accountHolderName="ruchitha";
		sbi1.balance=3000;
		System.out.println(sbi1.accountNumber);
		System.out.println(sbi1.accountHolderName);
		System.out.println(sbi1.balance);
		Bank sbi2=new Bank();
		sbi2.accountNumber=90123;
		sbi2.accountHolderName="sravani";
		sbi2.balance=2000;
		System.out.println(sbi2.accountNumber);
		System.out.println(sbi2.accountHolderName);
		System.out.println(sbi2.balance);
		Bank sbi3=new Bank();
		sbi3.accountNumber=90456;
		sbi3.accountHolderName="ganga";
		sbi3.balance=2000;
		System.out.println(sbi3.accountNumber);
		System.out.println(sbi3.accountHolderName);
		System.out.println(sbi3.balance);

		sbi.display();
		sbi1.display();
		sbi2.display();
		sbi3.display();
	
		
}

}
