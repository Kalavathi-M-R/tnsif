package com.tns.exception;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int d=0;
		try {
			int a = 42/d;
		}
		catch(NullPointerException e){
			System.out.println("exception handled"+ e.getMessage());
		}
		catch(ArithmeticException e){
			System.out.println("exception handled"+ e.getMessage());
		}
		catch(Exception e){
			System.out.println("exception handled"+ e.getMessage());
		}
		finally {
			System.out.println("It will always be executed");
		}
		System.out.println("Will not be printed");
	}

}
