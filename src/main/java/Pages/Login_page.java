package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Login_page {

    WebDriver driver;
    WebDriverWait wait;
    public Login_page(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,30);
    }
    By Email = By.xpath("//input[@data-qa='login-email']");
    By password =By.xpath("//input[@data-qa='login-password']");
    By signin_btn = By.xpath("//button[@data-qa='login-button']");
    public void set_email(String email)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='login-email']")));
        driver.findElement(Email).sendKeys(email);
    }
    public void set_password(String pass)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@data-qa='login-password']")));
        driver.findElement(password).sendKeys(pass);
    }
    public void click_on_signin_btn()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-qa='login-button']")));
        driver.findElement(signin_btn).click();
    }
}
