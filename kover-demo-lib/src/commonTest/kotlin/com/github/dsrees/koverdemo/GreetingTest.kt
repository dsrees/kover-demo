package com.github.dsrees.koverdemo

import com.github.dsrees.koverdemolib.Greeting
import kotlin.test.Test
import kotlin.test.assertEquals

class GreetingTest {
    @Test
    fun testGreeting() {
        assertEquals("Hello, World! WRONG VALUE", Greeting().greet())
    }
}
