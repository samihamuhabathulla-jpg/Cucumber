package StepDefinition;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.cucumber.java.en.*;

import java.time.Duration;
import java.util.List;

public class CartSteps {

    WebDriver driver;
    WebDriverWait wait;

    // -------------------- SETUP --------------------

    @Given("user opens DemoBlaze website for cart")
    public void user_opens_website() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // -------------------- SELECT PRODUCT --------------------

    @When("user selects product {string}")
    public void user_selects_product(String product) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(product))).click();
    }

    @When("user clicks on Add to cart")
    public void user_clicks_add_to_cart() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    @Then("product {string} should be added to cart")
    public void product_should_be_added_to_cart(String product) {
        driver.findElement(By.id("cartur")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[text()='" + product + "']")
        ));
    }

    // -------------------- NAVIGATION --------------------

    @When("user navigates back to homepage")
    public void user_navigates_back_to_homepage() {
        driver.findElement(By.id("nava")).click();
    }

    @When("user navigates to cart page")
    public void user_navigates_to_cart_page() {
        driver.findElement(By.id("cartur")).click();
    }

    // -------------------- VERIFY --------------------

    @Then("both products should be present in cart")
    public void both_products_should_be_present() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//tr[@class='success']"), 1
        ));
    }

    @Then("user should see product {string} in cart")
    public void user_should_see_product(String product) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[text()='" + product + "']")
        ));
    }

    // -------------------- REMOVE --------------------

    @Given("user has added product {string} to cart")
    public void user_has_added_product(String product) {
        user_opens_website();
        user_selects_product(product);
        user_clicks_add_to_cart();
    }

    @When("user deletes the product {string}")
    public void user_deletes_product(String product) {
        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//td[text()='" + product + "']/following-sibling::td/a")
        ));

        deleteBtn.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//td[text()='" + product + "']")
        ));
    }

    @Then("product {string} should be removed from cart")
    public void product_should_be_removed(String product) {
        List<WebElement> items = driver.findElements(By.xpath("//td[text()='" + product + "']"));
        if (!items.isEmpty()) {
            throw new AssertionError("Product still exists in cart");
        }
    }

    // -------------------- EMPTY CART --------------------

    @When("user deletes all products from cart")
    public void user_deletes_all_products() {

        while (true) {
            List<WebElement> deleteButtons = driver.findElements(By.linkText("Delete"));

            if (deleteButtons.isEmpty()) break;

            WebElement first = deleteButtons.get(0);
            first.click();

            wait.until(ExpectedConditions.stalenessOf(first));
        }
    }

    @Then("cart should be empty")
    public void cart_should_be_empty() {
        wait.until(ExpectedConditions.numberOfElementsToBe(
                By.xpath("//tr[@class='success']"), 0
        ));
        driver.quit();
    }
}