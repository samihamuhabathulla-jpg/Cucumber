package StepDefinition;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.cucumber.java.en.*;

import java.time.Duration;

public class LoginSteps {

    WebDriver driver = new ChromeDriver();
    WebDriverWait wait;
    @Given("user is on DemoBlaze homepage")
    public void user_is_on_demo_Blaze_homepage() {
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
    }

    @Given("user clicks on Login button")
    public void user_clicks_on_login_button() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();

        // Wait for login modal to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
    }

    @When("user enters valid username {string}")
    public void user_entes_valid_username(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(username);
    }

    @When("user enters valid password {string}")
    public void user_enters_valid_password(String password) {
        driver.findElement(By.id("loginpassword")).sendKeys(password);
    }

    @When("user clicks on Login submit button")
    public void user_clicks_on_login_submit_button() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Log in']"))).click();
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

        // Wait until welcome text appears
        WebElement welcome = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser"))
        );

        String welcomeText = welcome.getText();

        if (welcomeText.contains("Welcome")) {
            System.out.println(" Login Successful");
        } else {
            throw new AssertionError(" Login Failed");
        }

        driver.quit();
    }

    @When("user enters invalid username {string}")
    public void user_enters_invalid_username(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys(username);
    }

    @When("user enters invalid password {string}")
    public void user_enters_invalid_password(String password) {
        driver.findElement(By.id("loginpassword")).sendKeys(password);
    }

    @Then("user should see login error message")
    public void user_should_see_login_error_message() {

        // Wait for alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert message: " + alert.getText());
        alert.accept();

        driver.quit();
    }

    @When("user leaves username empty")
    public void user_leaves_username_empty() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).clear();
    }

    @When("user leaves password empty")
    public void user_leaves_password_empty() {
        driver.findElement(By.id("loginpassword")).clear();
    }

    @Then("user should see validation alert")
    public void user_should_see_validation_alert() {

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Validation Alert: " + alert.getText());
        alert.accept();

        driver.quit();
    }
}