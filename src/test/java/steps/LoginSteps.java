package steps;
import io.cucumber.java.en.*;
public class LoginSteps {
  @Given("I am on the login page") public void onLoginPage() { /* open demo login page */ }
  @When("I sign in with valid credentials") public void validLogin() { /* delegate to LoginPage object */ }
  @When("I sign in with an invalid password") public void invalidLogin() { }
  @Then("I should see the dashboard") public void seeDashboard() { }
  @Then("I should see an error message") public void seeError() { }
}
