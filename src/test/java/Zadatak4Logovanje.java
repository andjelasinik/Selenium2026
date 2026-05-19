import com.google.j2objc.annotations.Weak;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak4Logovanje {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://practicetestautomation.com//");

        WebElement practice = driver.findElement(By.id("menu-item-20"));
        practice.click();

        Thread.sleep(1000);
        WebElement testLogin = driver.findElement(By.linkText("Test Login Page"));
        testLogin.click();

        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("student");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("Password123");

        WebElement submit = driver.findElement(By.id("submit"));
        submit.click();

        String expected = "Logged In Successfully";
        WebElement title = driver.findElement(By.className("post-title"));
        Assert.assertEquals(title.getText(),expected);

        String expectedSubtitle= "Congratulations student. You successfully logged in!";
        WebElement subtitle = driver.findElement(By.xpath("/html/body/div/div/section/div/div/article/div[2]/p[1]/strong"));
        Assert.assertEquals(subtitle.getText(),expectedSubtitle);
    }
}
