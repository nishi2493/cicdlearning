package testng;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class day3 {
	
	
	@Test(groups= {"Smoke"})
	public void smoke3()
	{
			System.out.println("smoke3");

		}
	
 @Test
	public void mobilecarloan2(){
		System.out.println("day3 car loan");
	}
		@BeforeTest
		
		public void mobilecarloan1(){
			System.out.println("before Test");
		}
	
}
