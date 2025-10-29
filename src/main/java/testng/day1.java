package testng;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;




@Test(dataProvider="getdata")
public class day1 {

	public void mobilecarloan(String username,String password){
	System.out.println("mobile car loan");
	System.out.println(username);
	System.out.println(password);
	
}
	
	
	@Parameters({"URL"})
	@Test
	public void webmobileloan(String urlname)
	{
	System.out.println("mobile home loan");
	System.out.println(urlname);
	}
	
	
	@Test
	public void webcarloan(){
		System.out.println("web car loan");

	}
	
	@Test(enabled=false)
	public void smoke1()
	{
			System.out.println("smoke1");

		}

	@DataProvider
	public Object[][] getdata()
	{
Object[][] data=new Object[3][2];

data[0][0]="first username";
data[0][1]="first password";

data[1][0]="second username";
data[1][1]="second password";

data[2][0]="third username";
data[2][1]="third password";
return data;
	}
}

