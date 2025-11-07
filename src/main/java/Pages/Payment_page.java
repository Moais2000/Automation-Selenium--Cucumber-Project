package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Payment_page {

    WebDriver driver;
    WebDriverWait wait;

    public Payment_page(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,30);
    }
    By name_on_card= By.xpath("//input[@name='name_on_card']");
    By card_number=By.xpath("//input[@name='card_number']");
    By CVC = By.xpath("//input[@name='cvc']");
    By expiration_month=By.xpath("//input[@name='expiry_month']");
    By expiration_year=By.xpath("//input[@name='expiry_year']");
    By confirm_btn=By.id("submit");

    public void set_name_on_card(String name)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='name_on_card']")));
        driver.findElement(name_on_card).sendKeys(name);
    }
    public void set_card_no(String number)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='card_number']")));
        driver.findElement(card_number).sendKeys(number);
    }
    public void set_cvc(String no)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='cvc']")));
        driver.findElement(CVC).sendKeys(no);
    }
    public void set_exp_month(String mon)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='expiry_month']")));
        driver.findElement(expiration_month).sendKeys(mon);
    }
    public void set_exp_year(String yea)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='expiry_year']")));
        driver.findElement(expiration_year).sendKeys(yea);
    }
    public void click_confirm()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit")));
        driver.findElement(confirm_btn).click();
    }
}
