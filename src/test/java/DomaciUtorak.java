import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class DomaciUtorak {
    public static void main(String[] args) {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://www.google.com");


        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");
        js.executeScript("window.open()");

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());

        driver.navigate().to("https://www.wikipedia.org/");

        driver.switchTo().window(listaTabova.get(1));
        driver.navigate().to("https://www.github.com/");

        driver.switchTo().window(listaTabova.get(2));
        driver.navigate().to("https://www.reddit.com/");

        driver.switchTo().window(listaTabova.get(3));
        driver.navigate().to("https://www.bbc.com/");

        driver.switchTo().window(listaTabova.get(4));
        driver.navigate().to("https://www.joberty.com/");

        for (int i=0; i<listaTabova.size(); i++) {
            driver.switchTo().window(listaTabova.get(i));
            System.out.println(driver.getTitle());
            if(!(driver.getTitle().contains("GitHub") || driver.getTitle().contains("Reddit"))){
                driver.close();
            }
        }

    }
}
