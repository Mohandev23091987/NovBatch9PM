package Sep17;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProgramForWebDriverManager {


    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        //ChromeDriver driver = new ChromeDriver();

        WebDriver driver;




       driver= new ChromeDriver();



       driver.get("https://testautomationpractice.blogspot.com/");






    }



}
