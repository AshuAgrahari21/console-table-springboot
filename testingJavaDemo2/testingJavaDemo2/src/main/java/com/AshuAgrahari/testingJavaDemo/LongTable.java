package com.AshuAgrahari.testingJavaDemo;

public class LongTable implements Table {
	double height;
	double length;
	
	public LongTable() {
		this.height=200;
		this.length=400;
		
	}
	public String showDetails() {
		return "the table has height " +this.height + "and the lenth " +this.length;
	}

}
