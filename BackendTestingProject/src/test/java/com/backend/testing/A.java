package com.backend.testing;

public class A
{
//	public static void given()
//	{
//		System.out.println("Execute given mtd");
//	}
//	public static void when()
//	{
//		System.out.println("Execute when mtd");
//	}
//	public static void then()
//	{
//		System.out.println("Execute then mtd");
//	}
	
	public static A a()
	{
		System.out.println("Execute mth a");
		return new A();
	}
	public static A b()
	{
		System.out.println("Execute mth b");
		return new A();
	}
	public static B c()
	{
		System.out.println("Execute mth c");
		return new B();
	}
}
