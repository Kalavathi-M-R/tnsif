package com.tns.abstractclass;

public class Exec {
	public static void main(String[] args) {
		AbstractDemo d;
		d=new Square(2.0f);
		d.calculate();
		d.display();
		d=new Circle(5.0f);
		d.calculate();
		d.display();
	}

}


