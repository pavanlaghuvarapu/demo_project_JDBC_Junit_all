package com.lpu.test;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.lpu.Calculator;

public class TestCalculator {
	static Calculator c = null;
	
	@BeforeAll
	public static void CreateObject() {
		c = new Calculator();
		System.out.println("beforeAll");
		}
	@Test
	public void tetsadd() {
		int res = c.add(5, 3);
		Assertions.assertEquals(8, res);
		System.out.println("Test add");
	}
	
	
	@Test 
	public void testsubb() {
//		Calculator c = new Calculator();
		int res1 = c.sub(5, 8);
		Assertions.assertEquals(-3, res1);
		System.out.println("Test sub");
	}
	
	@Test
	public void testmulti() {
		int res2 = c.multi(2, 5);
		Assertions.assertEquals(10,res2);
		System.out.println("Test multi");
	}
	
	@AfterAll
	public static void afterall() {
		System.out.println("Test afterall");
		
	}

}
