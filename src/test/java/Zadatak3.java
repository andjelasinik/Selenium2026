import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {



//        Thread.sleep(2000);
//        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys("Wikipedia");
//        driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form/div[1]/div/textarea")).sendKeys(Keys.ENTER);
//
//        Thread.sleep(5000);
//        driver.findElement(By.xpath("/html/body/div[3]/main/ol/li[1]/div[1]/div[2]/h2/a")).click();
//
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("/html/body/main/div[2]/form/fieldset/div/input")).sendKeys("Nikola Tesla");
//        driver.findElement(By.xpath("/html/body/main/div[2]/form/fieldset/div/input")).sendKeys(Keys.ENTER);
//        //driver.findElement(By.xpath("/html/body/main/div[2]/form/fieldset/button/i")).click();


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://bing.com");

        Thread.sleep(3000);
        WebElement searchBox = driver.findElement(By.id("sb_form_q"));
        searchBox.sendKeys("Wikipedia");

        WebElement searchButton = driver.findElement(By.id("search_icon"));
        searchButton.click();

        Thread.sleep(3000);
        WebElement openLink = driver.findElement(By.linkText("Wikipedia"));
        openLink.click();

        ArrayList<String> tabList = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabList.get(1));

        WebElement searchBoxWikipedia = driver.findElement(By.id("searchInput"));
        searchBoxWikipedia.sendKeys("Nikola Tesla");

        WebElement searchButton1 = driver.findElement(By.cssSelector(".sprite.svg-search-icon"));
        searchButton1.click();




    }
}
