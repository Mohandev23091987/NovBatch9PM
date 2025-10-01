package Sep17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class MyFirstSeleniumProgram {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://datatables.net/examples/data_sources/ajax.html");

        Thread.sleep(3000);

        List<WebElement> allLinks =driver.findElements(By.tagName("a"));

        System.out.println("All links "+allLinks.size());

        for(WebElement link:allLinks){

            if(!(link.getText().isEmpty()) && link.getText().length()<10)
                System.out.println(link.getText());

        }


        //get all buttons
        //get all div
        //get all input fields

        //20
           for(WebElement link:allLinks){

            if(!(link.getText().isEmpty()) && link.getText().length()<10)
                System.out.println(link.getText());

        }

           for(WebElement link:allLinks){

            if(!(link.getText().isEmpty()) && link.getText().length()<10)
                System.out.println(link.getText());

        }

           for(WebElement link:allLinks){

            if(!(link.getText().isEmpty()) && link.getText().length()<10)
                System.out.println(link.getText());

        }















    }
}
