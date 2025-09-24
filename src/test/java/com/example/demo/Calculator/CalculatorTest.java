package com.example.demo.Calculator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalculatorTest {

	Calculator cal=new Calculator();
	@Test
	public void sumTest()
	{
		/*int actualResult=cal.sum(10, 3);
		int expectedResult=13;
		assertEquals(expectedResult,actualResult);*/
		assertEquals(13,cal.sum(10, 3));
	}

}
