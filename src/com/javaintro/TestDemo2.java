package com.javaintro;
class student1{
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
		super.finalize();
	}

}
public class TestDemo2 {
	static void show() {
		System.out.println("show method called");
		student1 s=new student1();
	}
	public static void main(String[] args) {
		student1 s1= new student1();
		student1 s2= new student1();
		student1 s3= new student1();
		 
		s1=null;
		s3=s1;
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		show();
		System.gc();
	
		
	}

}
