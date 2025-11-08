package com.seed.bms.model;

public class Account {
	private int accno,age;
	private String name,gen;
	private long mob,adh;
	private double bal;
	
	public Account(String name,String gen,int accno,int age,long mob,long adh ,double bal) {
		this.name=name;
		this.gen=gen;
		this.accno=accno;
		this.age=age;
		this.mob=mob;
		this.adh=adh;
		this.bal=bal;
		
	}

	
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno = accno;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGen() {
		return gen;
	}
	public void setGen(String gen) {
		this.gen = gen;
	}
	public long getMob() {
		return mob;
	}
	public void setMob(long mob) {
		this.mob = mob;
	}
	public long getAdh() {
		return adh;
	}
	public void setAdh(long adh) {
		this.adh = adh;
	}
	public double getBal() {
		return bal;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}


}
