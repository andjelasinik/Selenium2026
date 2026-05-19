import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak5 {
    public static void main(String[] args) throws InterruptedException {

        //https://wordpress.com/
        // Zadatak 5
        // Ulogovati se na wordpress i proverite da li ste ulogovani na vas nalog

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.navigate().to("https://wordpress.com/");

        WebElement loginButton = driver.findElement(By.linkText("Log in"));
        loginButton.click();

        Thread.sleep(3000);
        WebElement emailField = driver.findElement(By.id("usernameOrEmail"));

        Thread.sleep(3000);

        String email = "maskotezarodjendanebg@gmail.com";
        String username = "maskotezarodjendanebg";
        emailField.sendKeys(email);

        WebElement continueButton = driver.findElement(By.className("login__form-action"));
        continueButton.click();

        String password = "itbootcamp123";
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys(password);

        Thread.sleep(3000);
        WebElement submitButton = driver.findElement(By.className("login__form-action"));
        submitButton.click();

        Thread.sleep(3000);
        WebElement message = driver.findElement(By.className("masterbar__item-howdy-howdy"));
        Assert.assertTrue(message.getText().contains(username));

    }
}
