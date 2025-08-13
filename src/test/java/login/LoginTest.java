package login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    public static void main(String[] args) {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // Maximize window
            driver.manage().window().maximize();

            // Open the website
            driver.get("https://www.saucedemo.com/");

            // Explicit wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait for username field and enter username
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            usernameField.sendKeys("standard_user"); // Passing credentials here

            // Wait for password field and enter password
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
            passwordField.sendKeys("secret_sauce"); // Passing credentials here

            // Click login button
            WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
            loginBtn.click();

            // Verify login success by checking for "Products" title
            boolean loginSuccess = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[text()='Products']"))).isDisplayed();

            if (loginSuccess) {
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Login failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}