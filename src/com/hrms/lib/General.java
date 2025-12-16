package com.hrms.lib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;

import com.hrms.utility.Log;

public class General extends Global {
	public void openApplication()  {
	    driver = new FirefoxDriver();
		driver.navigate().to(url);
		System.out.println("Application Opened");// Console;
		Reporter.log("Open Apllication Completed"); // HTML Reporter;
        Log.info("Open Application Completed"); // User Defined;
		
	}
	public void closeApplication() {
	driver.close();
	System.out.println("CloseApllication Completed");// Console;
	Reporter.log("Close Apllication Completed"); // HTML Reporter;
	Log.info("Close Apllication Completed");
	}
	public void login() {
		driver.findElement(By.name(textbox_loginname)).sendKeys(username);
		driver.findElement(By.name(textbox_password)).sendKeys(password);
		driver.findElement(By.name(button_login)).click();
		System.out.println("LoginComplted");// Console;
		Reporter.log("Login Completed"); // HTML Reporter;
		Log.info("Login Completed"); // User Defined;

	}
	public void logout() {
		driver.findElement(By.linkText(link_Logout)).click();
		System.out.println("Logout Completed"); // Console;
		Reporter.log("Logout Comleted"); // HTML Reporter;
		Log.info("Logout Comleted"); // User Defined;

	}
	public void enterFrame() {
		driver.switchTo().frame(frame_empinfo);
		System.out.println("Enter Frame Completed");// Console;
		Reporter.log("Enter Frame Completed");// HTML Reporter;
		Log.info("Enter Frame Completed"); // Log file;

	}
	public void exitFrame() {
		driver.switchTo().defaultContent();
		System.out.println("Exit Frame Successfull");// Console;
		Reporter.log("Exit Frame Completed");// HTML Reporter;
		Log.info("Exit Frame Completed"); // User Defined;

	}
	public void addButton() {
		driver.findElement(By.xpath(add_button)).click();
		driver.findElement(By.name(textbox_firstname)).sendKeys(emp_fname);
		driver.findElement(By.name(textbox_lastname)).sendKeys(emp_lname);
		driver.findElement(By.id(Save_button)).click();
		System.out.println("New Employeee added");// Console;
		Reporter.log("New Employee added");// HTML Reporter;
		Log.info("New Employee added"); // User Defined;

	}
	public void editebutton() {
		driver.findElement(By.id(edite_button)).click();
		driver.findElement(By.name(textbox_firdtname)).sendKeys(empl_fname);
		driver.findElement(By.name(textbox_lasdname)).sendKeys(empl_lname);
		driver.findElement(By.name(textbox_mname)).sendKeys(empl_mname);
		driver.findElement(By.xpath(back_button)).click();
		System.out.println("Edite Application Completed");// Console;
		Reporter.log("Edite Application Completed");// HTML Reporter;
		Log.info("Edit Application Completed"); // User Defined;

	}

}
