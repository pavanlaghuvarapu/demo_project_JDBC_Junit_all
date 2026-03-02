package com.lpu.test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.lpu.jdbc.fetchingOperation;

public class fetchOperationTest {
	
	@Test
	public void fetchTest() {
		fetchingOperation fo = new fetchingOperation();
		boolean res = fo.fetch();
		assertTrue(res);
	}

}
