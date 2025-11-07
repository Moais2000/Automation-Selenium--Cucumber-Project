package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Products_page {
    WebDriver driver;
    WebDriverWait wait;

    public Products_page(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,30);
    }

    By search_field = By.id("search_product");
    By search_btn=By.id("submit_search");
    By Women_Link = By.linkText("WOMEN");
    By Men_link = By.linkText("MEN");
    By Kids_link = By.linkText("KIDS");
    By Dress_women = By.linkText("DRESS");
    By Top_women = By.linkText("TOP");
    By Saree_women=By.linkText("SAREE");
    By Polo = By.linkText("POLO");
    public void search_by_name(String name)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        driver.findElement(search_field).sendKeys(name);
    }
    public void click_on_search_btn()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit_search")));
        driver.findElement(search_btn).click();
    }
    public void show_categories_of_women()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("WOMEN")));
        driver.findElement(Women_Link).click();
    }
    public void show_categories_of_men()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("MEN")));
        driver.findElement(Men_link).click();
    }
    public void show_categories_of_kids()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("KIDS")));
        driver.findElement(Kids_link).click();
    }
    public void show_women_dresses()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("DRESS")));
        driver.findElement(Dress_women).click();
    }
    public void show_women_tops()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("TOP")));
        driver.findElement(Top_women).click();
    }
    public void show_women_saree()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("SAREE")));
        driver.findElement(Saree_women).click();
    }
    public void show_polo_products()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("POLO")));
        driver.findElement(Polo).click();
    }
}
