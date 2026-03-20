package com.AshuAgrahari.testingJavaDemo;

public class ShortTable implements Table {
	double height;
	double length;
	public ShortTable() {
		this.height=100;
		this.length=50;
		
		
	}
	public String showDetails() {
		return "The table has height " + this.height + " and the lenth " + this.length;
	}

}
