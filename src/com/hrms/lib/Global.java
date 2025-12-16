package com.hrms.lib;
import org.openqa.selenium.WebDriver;

public class Global  {
	public WebDriver driver;	
	//**********Test data;
	public String url = "https://ctcorphyd.com/SureshIT/login.php";
	public String username = "sureshit";
	public String password = "sureshit";
	public String emp_fname = "Ritika";
	public String emp_lname = "Kamble";
	public String empl_fname = "raniketan";
	public String empl_lname = "kkamble";
	public String empl_mname = "D"; //4188
	//*********Object And Element;
	public String textbox_loginname = "txtUserName";
	public String textbox_password = "txtPassword";
	public String button_login = "Submit";
	public String link_Logout = "Logout";
	public String frame_empinfo = "rightMenu";
	public String add_button = "//input[@value='Add']";
	public String textbox_firstname = "txtEmpFirstName";
	public String textbox_lastname = "txtEmpLastName";
	public String Save_button = "btnEdit";
	public String edite_button = "btnEditPers";
	public String iframe_empinfo = "_yuiResizeMonitor";
	public String textbox_firdtname = "txtEmpFirstName";
	public String textbox_lasdname = "txtEmpLastName";
	public String textbox_mname = "txtEmpMiddleName";
	public String back_button = "//input[@onclick='goBack()']";
	public String link_button = "Logout";
	
}
