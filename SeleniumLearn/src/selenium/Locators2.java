package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String name = "rahul";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String password = getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.className("signInBtn")).click();		
		Thread.sleep(3000);
		String loginSuccess = driver.findElement(By.tagName("p")).getText();
		System.out.println(loginSuccess); 
		Assert.assertEquals(loginSuccess, "You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class=\"login-container\"] h2")).getText(), "Hello "+name+",");
		driver.findElement(By.xpath("//*[text()='Log Out']")).click();
		driver.close();
	}
	
	public static String getPassword(ChromeDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		String passwordText = driver.findElement(By.cssSelector("form p")).getText();
		
		//Please use temporary password 'rahulshettyacademy' to Login
		String[] passwordArr = passwordText.split("'");
		//0th index => Please use temporary passoword
		//1st index => rahulshettyacademy' to Login
		//String[] passwordArr2 = passwordArr[1].split("'");
		//passwordArr2[0];
		String password = passwordArr[1].split("'")[0];
		//0th index => rahulshettyacademy
		//1st index => to Login
		return password;
		
		
		
	}

}
