package stepDefination;

import cucumber.api.PendingException;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.When;
import cucumber.api.java.en.Then;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import cucumber.api.java.en.And;
import cucumber.api.junit.Cucumber;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
public class hooksStep {
	
	@Before
	public void before() {
		System.out.println("User in Before Class");
	}
	
	@After
	public void after() {
		System.out.println("User in After Class");
	}
	
	@Before(order=0)
	public void before2() {
		System.out.println("User in Before Class2");
	}
	
	@After(order=0)
	public void after2() {
		System.out.println("User in After Class2");
	}
	
	@Before(order=1)
	public void befor3e() {
		System.out.println("User in Before Class3");
	}
	
	@After(order=1)
	public void after3() {
		System.out.println("User in After Class3");
	}
	
	@Before("@First")
	public void before1() {
		System.out.println("User in Before Class1");
	}
	
	@After ("@First")
	public void after1() {
		System.out.println("User in After Class1");
	}

	@Given("^User is in the home page$")
	public void user_is_in_the_home_page() {
		System.out.println("User is in the home page");
	}

	@Given("^User is on the Myaccount Page$")
	public void user_is_on_the_myaccount_page() {
		System.out.println("User is on the Myaccount Page");
	}

	@Given("^User is on the profile page$")
	public void user_is_on_the_profile_page() {
		System.out.println("User is on the profile page");
	}

	@When("^User click on My Account$")
	public void user_click_on_my_account() {
		System.out.println("User click on My Account");
	}

	@When("^User Click on KYC Page$")
	public void user_click_on_kyc_page() {
		System.out.println("User Click on KYC Page");
	}

	@When("^user click in the Change Password page$")
	public void user_click_in_the_change_password_page() {
		System.out.println("user click in the Change Password page");
	}

	@Then("^User move to home page$")
	public void user_move_to_home_page() {
		System.out.println("User move to home page");
	}

	@Then("^User move to KYC Page$")
	public void user_move_to_kyc_page() {
		System.out.println("User move to KYC Page");
	}

	@Then("^User sumbit the PAN and Aadhar Details$")
	public void user_sumbit_the_pan_and_aadhar_details() {
		System.out.println("User sumbit the PAN and Aadhar Details");
	}

	@Then("^User move to Change Password Page$")
	public void user_move_to_change_password_page() {
		System.out.println("User move to Change Password Page");
	}

	@Then("^User Submit the New Passord$")
	public void user_submit_the_new_passord() {
		System.out.println("User Submit the New Passord");
	}

	@And("^User Enter PAN and Aadhar Details$")
	public void user_enter_pan_and_aadhar_details() {

	}

	@And("^User Enter New Password$")
	public void user_enter_new_password() {

	}

}