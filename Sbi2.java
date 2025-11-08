package com.seed.bms.impl;
import com.seed.bms.service.*;



	
	import com.seed.bms.model.*;

	public class Sbi2 implements Rbi {

	    public Account createAccount(String n, String g, int age, long mob, long add, double bal) {
	        return new Account(n, g, (int)(Math.random()*1000), age, mob, add, bal); // Random accno
	    }

	    public void displayDetails(Account c) {
	        System.out.println("Name: " + c.getName());
	        System.out.println("Gender: " + c.getGen());
	        System.out.println("Account No: " + c.getAccno());
	        System.out.println("Age: " + c.getAge());
	        System.out.println("Mobile: " + c.getMob());
	        System.out.println("Aadhaar: " + c.getAdh());
	        System.out.println("Balance: ₹" + c.getBal());
	    }

	    public void depositMoney(Account c, double dp) {
	        c.setBal(c.getBal() + dp);
	        System.out.println("Deposited ₹" + dp + ". New Balance: ₹" + c.getBal());
	    }

	    public void withdrawMoney(Account c, double wid) {
	        if (wid <= c.getBal()) {
	            c.setBal(c.getBal() - wid);
	            System.out.println("Withdrawn ₹" + wid + ". Remaining Balance: ₹" + c.getBal());
	        } else {
	            System.out.println("Insufficient Balance");
	        }
	    }

	    public void checkBalance(Account c) {
	        System.out.println("Current Balance: ₹" + c.getBal());
	    }
	}



