package com.lpu.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.lpu.jdbc.updateOperation;

public class updateoperationTest {
	
	@Test
	public void testupdate() {
		updateOperation op = new updateOperation();
		boolean res = op.update();
		assertTrue(res);
	}

}
