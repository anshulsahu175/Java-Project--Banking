
package com.seed.bms.service;
import com.seed.bms.model.*;


public interface Rbi {
	public Account createAccount(String n,String g,int age,long mob,long add,double bal);
	public void displayDetails(Account c);
	public void depositMoney(Account c,double dp);
	public void withdrawMoney(Account c,double wid);
	public void checkBalance(Account c);

}
