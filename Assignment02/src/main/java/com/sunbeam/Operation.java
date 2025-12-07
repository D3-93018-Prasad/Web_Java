package com.sunbeam;

public class Operation {
	private double num1;
	private double num2;
	private String op;
	private double result;
	public Operation(double num1, double num2, String op, double result) {
		super();
		this.num1 = num1;
		this.num2 = num2;
		this.op = op;
		this.result = result;
	}
	public double getNum1() {
		return num1;
	}
	public void setNum1(double num1) {
		this.num1 = num1;
	}
	public double getNum2() {
		return num2;
	}
	public void setNum2(double num2) {
		this.num2 = num2;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public double getResult() {
		return result;
	}
	public void setResult(double result) {
		this.result = result;
	}
	@Override
	public String toString() {
		return "Operation [num1=" + num1 + ", num2=" + num2 + ", op=" + op + ", result=" + result + "]";
	}
	
	

}
