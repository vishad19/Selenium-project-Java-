
package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegistrationTests {

    WebDriver driver;
    WebDriverWait wait;

    String BASE_URL = "http://localhost:8000";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(BASE_URL);

        driver.manage().deleteAllCookies();

        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("localStorage.clear();");

        driver.navigate().refresh();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("registerCard")));
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }

    // REGISTER USER

    public void registerUser(String name, String email,
            String studentId, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("registerCard")));

        driver.findElement(By.id("regName")).clear();
        driver.findElement(By.id("regName")).sendKeys(name);

        driver.findElement(By.id("regEmail")).clear();
        driver.findElement(By.id("regEmail")).sendKeys(email);

        driver.findElement(By.id("regStudentId")).clear();
        driver.findElement(By.id("regStudentId")).sendKeys(studentId);

        driver.findElement(By.id("regPassword")).clear();
        driver.findElement(By.id("regPassword")).sendKeys(password);

        driver.findElement(By.id("confirmPassword")).clear();
        driver.findElement(By.id("confirmPassword")).sendKeys(password);

        WebElement terms = driver.findElement(By.id("terms"));

        if (!terms.isSelected()) {
            terms.click();
        }

        driver.findElement(By.id("registerBtn")).click();
    }

    // OPEN REGISTRATION FORM

    public void openRegistration() {

        if (!driver.findElement(By.id("registerCard")).isDisplayed()) {

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("showRegister"))).click();
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("registerCard")));
    }

    // OPEN LOGIN FORM

    public void openLogin() {

        if (!driver.findElement(By.id("loginCard")).isDisplayed()) {

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("showLogin"))).click();
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("loginEmail")));
    }

    // VALID REGISTRATION

    @Test
    public void validRegistrationTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU101", "Rahul@123");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("loginCard")));

        Assert.assertTrue(
                driver.findElement(By.id("loginCard")).isDisplayed());

        Assert.assertTrue(
                driver.findElement(By.id("messageBox"))
                        .getText().toLowerCase().contains("success"));
    }

    // DUPLICATE EMAIL

    @Test
    public void duplicateEmailTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU101", "Rahul@123");

        openRegistration();

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU102", "Rahul@123");

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("messageBox"), "already"));

        Assert.assertTrue(
                driver.findElement(By.id("messageBox"))
                        .getText().toLowerCase().contains("already"));
    }

    // PASSWORD MISMATCH

    @Test
    public void passwordMismatchTest() {

        driver.findElement(By.id("regName")).sendKeys("Amit");

        driver.findElement(By.id("regEmail")).sendKeys("amit@gmail.com");

        driver.findElement(By.id("regStudentId")).sendKeys("STU103");

        driver.findElement(By.id("regPassword")).sendKeys("Amit@123");

        driver.findElement(By.id("confirmPassword")).sendKeys("Wrong@123");

        driver.findElement(By.id("terms")).click();

        driver.findElement(By.id("registerBtn")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("messageBox"), "match"));

        Assert.assertTrue(
                driver.findElement(By.id("messageBox"))
                        .getText().toLowerCase().contains("match"));
    }

    // DUPLICATE EMAIL CASE TEST

    @Test
    public void duplicateEmailCaseTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU104", "Rahul@123");

        openRegistration();

        registerUser("Rahul Sharma", "RAHUL@gmail.com",
                "STU105", "Rahul@123");

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("messageBox"), "already"));

        Assert.assertTrue(
                driver.findElement(By.id("messageBox"))
                        .getText().toLowerCase().contains("already"));
    }

    // VALID LOGIN

    @Test
    public void validLoginTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU106", "Rahul@123");

        openLogin();

        driver.findElement(By.id("loginEmail")).clear();

        driver.findElement(By.id("loginEmail"))
                .sendKeys("rahul@gmail.com");

        driver.findElement(By.id("loginPassword"))
                .sendKeys("Rahul@123");

        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("successCard"))).isDisplayed());
    }

    // LOGIN EMAIL CASE TEST

    @Test
    public void loginEmailCaseTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU107", "Rahul@123");

        openLogin();

        driver.findElement(By.id("loginEmail")).clear();

        driver.findElement(By.id("loginEmail"))
                .sendKeys("RAHUL@gmail.com");

        driver.findElement(By.id("loginPassword"))
                .sendKeys("Rahul@123");

        driver.findElement(By.id("login-button")).click();

        Assert.assertTrue(wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("successCard"))).isDisplayed());
    }

    // INCORRECT PASSWORD

    @Test
    public void incorrectPasswordTest() {

        registerUser("Rahul Sharma", "rahul@gmail.com",
                "STU108", "Rahul@123");

        openLogin();

        driver.findElement(By.id("loginEmail")).clear();

        driver.findElement(By.id("loginEmail"))
                .sendKeys("rahul@gmail.com");

        driver.findElement(By.id("loginPassword"))
                .sendKeys("Wrong@123");

        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.id("messageBox"), "Invalid"));

        Assert.assertTrue(
                driver.findElement(By.id("messageBox"))
                        .getText().toLowerCase().contains("invalid"));
    }
}
