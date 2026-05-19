import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.lang.annotation.Target;
import java.time.Duration;

public class DomaciPonedeljakAnotacije {

        WebDriver driver;
        WebDriverWait wait;
        String username = "aanndjelassiinnik";
        String password = "Itbootcamp1";

        @BeforeClass
        public void setUp() {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.manage().window().maximize();
            driver.navigate().to("https://practice.expandtesting.com/login");
        }

        @BeforeMethod
        public void pageSetUp() {
            WebElement homeButton = driver.findElement(By.linkText("Home"));
            homeButton.click();
        }

        @Test (priority = 10)
        public void successfulRegistration() throws InterruptedException {

            Thread.sleep(3000); //PROBALA SAM SA EXPLICIT WAIT I NECE DA RADI
            //wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Test Register Page"))));
            WebElement registerPage = driver.findElement(By.linkText("Test Register Page"));
            registerPage.click();

            WebElement registerForm = driver.findElement(By.className("container"));
            Assert.assertTrue(registerForm.isDisplayed());

            WebElement usernameFeild = driver.findElement(By.className("form-control"));
            WebElement passwordField = driver.findElement(By.id("password"));
            WebElement confirmPasswordField = driver.findElement(By.id("confirmPassword"));

            usernameFeild.clear();
            usernameFeild.sendKeys(username);
            passwordField.clear();
            passwordField.sendKeys(password);
            confirmPasswordField.clear();
            confirmPasswordField.sendKeys(password);

            WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
            submitButton.click();

            WebElement successfulMessage = driver.findElement(By.id("flash"));
            Assert.assertTrue(successfulMessage.isDisplayed());

            WebElement loginForm = driver.findElement(By.id("submit-login"));
            Assert.assertTrue(loginForm.isDisplayed());
        }

        @Test (priority = 20)
        public void emptyFieldForRegistration() throws InterruptedException {

            wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Test Register Page"))));
            WebElement registerPage = driver.findElement(By.linkText("Test Register Page"));
            registerPage.click();

            WebElement registerForm = driver.findElement(By.className("container"));
            Assert.assertTrue(registerForm.isDisplayed());

            WebElement usernameFeild = driver.findElement(By.className("form-control"));
            WebElement passwordField = driver.findElement(By.id("password"));

            usernameFeild.clear();
            usernameFeild.sendKeys(username);
            passwordField.clear();
            passwordField.sendKeys(password);

            WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
            submitButton.click();

            WebElement allFieldsAreRequiredMessage = driver.findElement(By.id("flash-message"));
            Assert.assertEquals(allFieldsAreRequiredMessage.getText(),"All fields are required.");

            WebElement registerFormAfter = driver.findElement(By.className("card-body"));
            Assert.assertTrue(registerFormAfter.isDisplayed());

        }

        @Test (priority = 30)
        public void successfulLogIn() {

            WebElement logInPage = driver.findElement(By.linkText("Test Login Page"));
            logInPage.click();

            WebElement logInUsernameField = driver.findElement(By.cssSelector("input[type='text']"));
            WebElement logInPasswordField = driver.findElement(By.cssSelector("input[type='password']"));
            logInUsernameField.clear();
            String username = "practice";
            logInUsernameField.sendKeys(username);
            logInPasswordField.clear();
            String password = "SuperSecretPassword!";
            logInPasswordField.sendKeys(password);
            WebElement submitButton = driver.findElement(By.id("submit-login"));
            submitButton.click();

            WebElement successLogInMessage = driver.findElement(By.id("flash-message"));
            Assert.assertTrue(successLogInMessage.isDisplayed());

            WebElement welcomeMessage = driver.findElement(By.className("page-layout"));
            Assert.assertTrue(welcomeMessage.getText().contains(username));

            WebElement logOutButtonDisplayed = driver.findElement(By.cssSelector(".icon-2x.icon-signout"));
            Assert.assertTrue(logOutButtonDisplayed.isDisplayed());
        }

        @Test (priority = 40)
        public void wrongPasswordForLogin() throws InterruptedException {

            Thread.sleep(3000); //ISKACE POP UP MORALA SAM DA DODAM DA GA ISKLJUCIM
            wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.linkText("Test Login Page"))));
            WebElement logInPage = driver.findElement(By.linkText("Test Login Page"));
            logInPage.click();

            WebElement logInUsernameField = driver.findElement(By.cssSelector("input[type='text']"));
            WebElement logInPasswordField = driver.findElement(By.cssSelector("input[type='password']"));
            logInUsernameField.clear();
            String username = "practice";
            logInUsernameField.sendKeys(username);
            logInPasswordField.clear();
            String password = "SuperSecretPassword";
            logInPasswordField.sendKeys(password);
            WebElement submitButton = driver.findElement(By.id("submit-login"));
            submitButton.click();

            WebElement wrongPasswordMessage = driver.findElement(By.id("flash-message"));
            Assert.assertTrue(wrongPasswordMessage.isDisplayed());

            WebElement loginForm = driver.findElement(By.className("card-body"));
            Assert.assertTrue(loginForm.isDisplayed());
        }

        @AfterMethod
        public void clearCookies() {
            driver.manage().deleteAllCookies();
        }

        @AfterClass
        public void tearDown() {
            driver.quit();
        }

    }


