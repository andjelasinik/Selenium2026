import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class DomaciCetvrtak {
    public static void main(String[] args) throws InterruptedException {

        //VALIDNI KREDENCIJALI

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://www.saucedemo.com/");

        WebElement usernameField = driver.findElement(By.id("user-name"));
        String usernameValid = "standard_user";
        usernameField.sendKeys(usernameValid);
        WebElement passwordField = driver.findElement(By.id("password"));
        String passwordValid = "secret_sauce";
        passwordField.sendKeys(passwordValid);
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        String expectedURL = "https://www.saucedemo.com/inventory.html";
        String actualURL = (driver.getCurrentUrl());
        Assert.assertEquals(actualURL,expectedURL);

        WebElement subtitle = driver.findElement(By.className("title"));
        Assert.assertEquals(subtitle.getText(),"Products");

        WebElement openMenu = driver.findElement(By.id("react-burger-menu-btn"));
        Assert.assertEquals(openMenu.getText(),"Open Menu");

        //LOGOUT

        openMenu.click();
        Thread.sleep(1000);
        WebElement logoutButton = driver.findElement(By.id("logout_sidebar_link"));
        logoutButton.click();


        //NEVALIDNI KREDENCIJALI

        Thread.sleep(2000);
        WebElement usernameWrongInput = driver.findElement(By.id("user-name"));
        String usernameInvalid = "locked_out_user";
        usernameWrongInput.sendKeys(usernameInvalid);
        WebElement passwordField1 = driver.findElement(By.id("password"));
        passwordField1.sendKeys(passwordValid);
        WebElement loginButton1 = driver.findElement(By.id("login-button"));
        loginButton1.click();


        WebElement errorMessage = driver.findElement(By.cssSelector(".error-message-container.error"));
        String expectedMessage = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(errorMessage.getText(),expectedMessage);

        String expectedURL1 = "https://www.saucedemo.com/";
        String actualURL1 = (driver.getCurrentUrl());

        Thread.sleep(3000);
        Assert.assertEquals(actualURL1,expectedURL1);

        WebElement loginBox = driver.findElement(By.className("login-box"));
        Assert.assertTrue(loginBox.isDisplayed());

    }
}
