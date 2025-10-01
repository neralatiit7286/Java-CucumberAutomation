package StepDefinitions;

import PageObject.BasePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	BasePage basePage = new BasePage();
	
	@Given("that the user is on the ToolsQA website")
	public void that_the_user_is_on_login_page() throws InterruptedException {
	    basePage.openBrowser();
	    basePage.goToWebsite();
	}

	@When("the user enters the necessary details")
	public void the_user_enters_necessary_details() throws InterruptedException {
		basePage.enterDetails();
	}

	@Then("the user should see that the information in the modal is the same from the users input")
	public void check_the_details() {
		basePage.check_details();
	}
	
	@Given("the user navigate to Web Tables page")
	public void user_navigates_to_web_tables_page() {
		basePage.navigateToWebTablesPage();
	}

	@When("the user tries to add an entry")
	public void user_tries_to_add_data() {
		basePage.userAddsAnEntry();
	}
	
	@When("the user tries to edit a data")
	public void user_tries_to_edit_data() {
		basePage.editEntry();
	}
	
	@When("the user tries to delete an entry")
	public void user_tries_to_delete_data() throws InterruptedException  {
		basePage.deleteEntry();
	}
	
	@Then("the user should see the new data is added on the list")
	public void should_see_added_data() throws InterruptedException {
		Thread.sleep(5000);
		basePage.verifyAddedData();
	}
	
	@Then("the user should see the new details on the list")
	public void should_see_new_deatils() throws InterruptedException {
		Thread.sleep(5000);
		basePage.verifyEditedData();
	}
	
	@Then("Verify that the data is deleted from the list")
	public void verify_deleted_data() throws InterruptedException {
		Thread.sleep(5000);
		basePage.verifyDeletedEntry();
	}
}
