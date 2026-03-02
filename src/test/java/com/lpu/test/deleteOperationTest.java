package com.lpu.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.lpu.jdbc.deleteOperation;

public class deleteOperationTest {
	
	
	@Test
	public void testdelete() {
		deleteOperation op = new deleteOperation();
		
		boolean res = op.deleteStudent();
		assertTrue(res);
		
	}

}
