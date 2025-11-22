package com.BddLogin;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stefdef {
	 WebDriver driver;
	 
@Given("open any browser")
public void open_any_browser() {
    driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
}

@Given("go to application page")
public void go_to_application_page() {
  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login ");  
}

@When("put valid user")
public void put_valid_user() {
    driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
}

@When("put valid password")
public void put_valid_password() {
	 driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");
}

@When("click login button")
public void click_login_button() {
	driver.findElement(By.xpath("//*[@type='submit']")).click();
}

@Then("login should pass and logout should visible")
public void login_should_pass_and_logout_should_visible() {
	
	driver.findElement(By.xpath("//*[@class='oxd-userdropdown-name']")).click();
	
	Boolean status = driver.findElement(By.xpath("//*[text()='Logout']")).isDisplayed();
	 System.out.println("");
	 driver.quit();
}
		
@When("put wrong password")
public void put_wrong_password() {
	 driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin1234"); 
}

@Then("login should fail and logout should not visible")
public void login_should_fail_and_logout_should_not_visible() {

	try {
		Boolean status = driver.findElement(By.xpath("//*[text()='Logout']")).isDisplayed();
		 System.out.println("");
	} catch (Exception e) {
		e.printStackTrace();
	}
	 
	 driver.quit();
}


	
	
}
