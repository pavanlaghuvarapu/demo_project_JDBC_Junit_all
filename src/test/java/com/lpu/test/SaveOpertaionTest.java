package com.lpu.test;
//package com.lpu.jdbc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.lpu.jdbc.SaveOpertaion;

public class SaveOpertaionTest {

    @Test
    void testInsertStudent() {

        SaveOpertaion operation = new SaveOpertaion();

        boolean result = operation.insertStudent();

        assertTrue(result);
    }
}

