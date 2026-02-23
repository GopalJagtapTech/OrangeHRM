package stepdefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.DashboardPage;
import org.testng.Assert;

public class LoginSteps {

    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Given("User navigates to the OrangeHRM login page")
    public void user_navigates_to_the_orange_hrm_login_page() {

        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
    }

    @Then("Login page should be displayed with required elements")
    public void login_page_should_be_displayed() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
    }

    @When("User enters username {string}")
    public void user_enters_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("User enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("User clicks on the login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("User should be redirected to the dashboard page")
    public void user_should_be_redirected_to_the_dashboard_page() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());
    }

    @Then("Dashboard page title should be displayed")
    public void dashboard_page_title_should_be_displayed() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());
    }
}