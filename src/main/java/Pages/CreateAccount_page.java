package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateAccount_page {
    WebDriver driver;
    WebDriverWait wait;

    public CreateAccount_page(WebDriver driver)
    {
        this.driver=driver;
        wait= new WebDriverWait(driver,30);
    }
    By radio_btn = By.id("id_gender1");
    By password = By.id("password");
    By day = By.id("days");
    By month = By.id("months");
    By year = By.id("years");
    By first_name =By.id("first_name");
    By last_name=By.id("last_name");
    By address1=By.id("address1");
    By Country=By.id("country");
    By state = By.id("state");
    By city =By.id("city");
    By zip_code =By.id("zipcode");
    By mobile_number = By.id("mobile_number");
    By create_account_btn=By.xpath("//button[@data-qa='create-account']");

    public void select_title()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender1")));
        driver.findElement(radio_btn).click();
    }
    public void set_pass(String Password)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        driver.findElement(password).sendKeys(Password);
    }
    public void set_day(String Day_value)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("days")));
        WebElement day_list = driver.findElement(day);

        Select oselect = new Select(day_list);
        oselect.selectByVisibleText(Day_value);
    }
    public void set_month(String Month_value)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("months")));
        WebElement month_list = driver.findElement(month);

        Select oselect = new Select(month_list);
        oselect.selectByVisibleText(Month_value);
    }
    public void set_year(String Year_value)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("years")));
        WebElement year_list = driver.findElement(year);

        Select oselect = new Select(year_list);
        oselect.selectByVisibleText(Year_value);
    }

    public void set_firstName(String fname)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first_name")));
        driver.findElement(first_name).sendKeys(fname);
    }

    public void set_lastName(String lname)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last_name")));
        driver.findElement(last_name).sendKeys(lname);
    }
    public void set_address(String add)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("address1")));
        driver.findElement(address1).sendKeys(add);
    }
    public void set_country(String count)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("country")));
        WebElement country_list = driver.findElement(Country);

        Select oselect = new Select(country_list);
        oselect.selectByVisibleText(count);
    }
    public void set_state(String st)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("state")));
        driver.findElement(state).sendKeys(st);
    }
    public void set_city(String ci)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("city")));
        driver.findElement(city).sendKeys(ci);
    }
    public void set_zipcode(String code)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("zipcode")));
        driver.findElement(zip_code).sendKeys(code);
    }
    public void set_mobile_phone(String phone)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mobile_number")));
        driver.findElement(mobile_number).sendKeys(phone);
    }
    public void click_on_create_acc_btn()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@data-qa='create-account']")));
        driver.findElement(create_account_btn).click();
    }

}
