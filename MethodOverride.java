package com.core;

class A1
{
	void show()
	{
		System.out.println("Show From Class A1");
	}
}
class B1 extends A1
{
	void show()
	{
		super.show();
		System.out.println("Show From Class B1");
	}
}
class C1 extends B1
{
	void show()
	{
		super.show();
		System.out.println("Show From Class C1");
	}
}

public class MethodOverride {

	public static void main(String[] args) {
		C1 c=new C1();
		c.show();
	}
}
