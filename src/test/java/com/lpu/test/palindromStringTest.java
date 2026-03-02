package com.lpu.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.lpu.PalindromeString;

public class palindromStringTest {
	
	@Test
	public static void TestPalindromeString() {
		
	PalindromeString ps = new PalindromeString();
	boolean res = ps.isPalindrome("pavan");
	Assertions.assertEquals("true",res);
	}
	
	

}
