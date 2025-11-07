package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUp_page {

    WebDriver driver;
    WebDriverWait wait;
    public SignUp_page(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,30);
    }
    By Name = By.xpath("//input[@data-qa='signup-name']");
    By Email = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]");
    By signup_btn = By.xpath("//button[@data-qa='signup-button']");
    public void set_name(String name)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='signup-name']")));
        driver.findElement(Name).sendKeys(name);
    }
    public void set_email(String email)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]")));
        driver.findElement(Email).sendKeys(email);
    }
    public void click_on_signup_btn()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-qa='signup-button']")));
        driver.findElement(signup_btn).click();
    }

}
