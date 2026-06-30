import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TravelInsurance {
    public static  void main(String[] args){
        WebDriver driver=new EdgeDriver();
        driver.get("https://www.policybazaar.com/");
        driver.manage().window().maximize();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement travelInsurance = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[2]/section/div[7]"))
        );
        travelInsurance.click();

        WebElement country = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("country")
                )
        );
        country.sendKeys("United Kingdom");
        country.sendKeys(Keys.ENTER);

        WebElement startDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//*[@class='newPq_duration_wrap__dateCol'])[1]")
                )
        );

        startDate.click(); // open calendar

        WebElement sDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@aria-label,'30')]")
                )
        );

        sDate.click();

        WebElement endDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//button[normalize-space()='7'])[last()]")
                )
        );

        endDate.click();
        //Done Button
      WebElement doneBtn=driver.findElement(By.xpath("(//*[@class='travel_main_cta'])[2]"));
      doneBtn.click();
// Add travellers
      WebElement addTravellers = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("+ Add travellers")
                )
        );
        addTravellers.click();

        //number of travellers
        WebElement radioBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//*[contains(@class,'memSelectRadioWrapper__radio')])[2]")
                )
        );

        radioBtn.click();

        //age of 1st traveller
        driver.findElement(By.xpath("//div[@id='0']")).click();
        driver.findElement(By.xpath("//div/label[@for='21 years_undefined']")).click();

        // age of 2nd traveller
        driver.findElement(By.xpath("//div[@id='1']")).click();
        driver.findElement(By.xpath("//div/label[@for='22 years_undefined']")).click();

        // radio foryes or no
        driver.findElement(By.xpath("//div[@class='options_box_wrapper__option'][2]")).click();
        //done btn
        WebElement doneBtn1=driver.findElement(By.xpath("(//*[@class='travel_main_cta'])[2]"));
        doneBtn1.click();

        //Explore plans
        WebElement explorePlans=driver.findElement(By.xpath("(//*[@class='travel_main_cta'])[1]"));
        explorePlans.click();



    }
}
