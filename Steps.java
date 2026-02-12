

package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class step {

	WebDriver driver;
	
	
	@Given("open browser")
	public void method1() {
		
		driver = new ChromeDriver();
		
	}
	
	@And("go to URL")
	public void method2() {
			
		driver.get("https://www.automationexercise.com/");	
			
			
	}
	
	@Then("click on login")
	public void method3(){
		
		driver.findElement(By.linkText("Signup / Login")).click();
	}
	
	@When("user enter data in email and password")
	public void method4() {
		
		
		driver.findElement(By.name("email")).sendKeys("bhanuprasadpg41@gmail.com");
		driver.findElement(By.name("password")).sendKeys("12345");
		
	}
	
	@And("click on login button")
	public void method5() {
		
		
		driver.findElement(By.cssSelector(".btn-default")).click();
		
	}
	
	
	
}


