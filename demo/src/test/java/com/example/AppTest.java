package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AppTest {
    @Test
   // @Disabled
   @Order(2)
    public void testGreeting(){
        assertNotEquals("Hello", new App().greeting());
        System.out.println("Greeting tested successfully");
    }
   @Test
   @Order(1)
    public void testGetDate(){
        assertEquals(java.time.LocalDate.now(), new App().getDate());
        System.out.println("Date tested successfully");

    }
    @BeforeAll
    public void doThisBeforeAll(){
        System.out.println("This is executed before all tests");
    
    }
    @AfterAll
    public void doThisAfterAll(){
        System.out.println("This is executed After all tests");
    }

    @BeforeEach
    public void doThisBeforeEach(){
        System.out.println("This is executed before each test");
    }

    @AfterEach
    public void doThisAfterEach(){
        System.out.println("This is executed after each test");
    }
}