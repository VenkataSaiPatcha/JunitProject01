package com.sai.junit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest 
{
	@Test
	public void testWithPositives()
	{
		Arthimetic a1 = new Arthimetic();
		float excepted = 30.0f;
		float actual = a1.sum(10.0f, 20.0f);	
		assertEquals(excepted, actual);
	}
	@Test
	public void testWithNegatives()
	{
		Arthimetic a1 = new Arthimetic();
		float excepted = -30.0f;
		float actual =a1.sum(-10.0f, -20.0f);
		assertEquals(excepted, actual);
	}
	@Test
	public void testWithZeros()
	{
		Arthimetic a1 = new Arthimetic();
		float excepted=0.0f;
		float actual = a1.sum(0.0f, 0.0f);
		assertEquals(excepted, actual);
	}
	@Test
	public void testWithMixedValues()
	{
		Arthimetic a1 = new Arthimetic();
		float excepted=-10.0f;
		float actual = a1.sum(-20.0f, 10.0f);
		assertEquals(excepted, actual);
	}
}
