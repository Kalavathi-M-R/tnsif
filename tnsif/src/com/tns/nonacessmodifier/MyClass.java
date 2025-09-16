package com.tns.nonacessmodifier;

public class MyClass {
private int section;
static int srNo;

static {
	System.out.println("Static block");
	
}
public MyClass() {
	super();
	System.out.println("default constructor");
}
static void display() {
	System.out.println("Static method");
	
	
}
@Override
public String toString() {
	return "Myclass [section=" + section + "]";
}



}