package com.javaintro;

public class TestDemo1 {
	static {
		TestDemo1 t= new TestDemo1();
		t.method2();
	}
	static void method1() {
		method3();
		System.out.println("method1 called!!");
	
	}
	void method2() {
		method4();
		System.out.println("method2 called!!");
	}
	static void method3() {
	
		System.out.println("method3 called!!");
		
		
	}
	void method4() {
		method1();
		System.out.println("method4 called!!");
	}

	public static void main(String[] args) {
		System.out.println("main method started!!");
		
		System.out.println("main method ended!!");
		
		

	}
}
