package com.royal.bean;

public class StudentBean {
	
	private int rno,std;
	private String name;
	public StudentBean(int rno, String name,int std) {
		super();
		this.rno = rno;
		this.name = name;
		this.std = std;
		
	}
	public int getRno() {
		return rno;
	}
	public void setRno(int rno) {
		this.rno = rno;
	}
	public int getStd() {
		return std;
	}
	public void setStd(int std) {
		this.std = std;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	

}
