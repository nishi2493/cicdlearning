package testng;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class day2 {

	
	@Parameters({"URL"})
	@Test
	public void webhomeloan(String url)
	{
			System.out.println("web home loan");
			System.out.println(url);
		}
	
	


	@AfterTest
	public void webappiumloan()
	{
			System.out.println("after web appium loan");

		}
	
	@Test(groups= {"Smoke"})
	public void smoke2()
	{
			System.out.println("smoke2");

		}
}
