package StepDefs;

import Pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.util.List;

public class StepsDefs_tests {

    WebDriver driver;
    WebDriverWait wait;
    SignUp_page obj1;
    CreateAccount_page obj2;
    Login_page obj3;
    Products_page obj4;
    Payment_page obj5;
    String Before_remove;


    @Given("user open browser and navigate landing page")
    public void Setup_and_Navigation()
    {
        WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/login");
        wait= new WebDriverWait(driver,30);

    }

    @When("user enter valid name and email then click on signup button")
    public void Enter_validName_and_validEmail_then_click_on_signup_btn() throws InterruptedException {
        obj1 = new SignUp_page(driver);

        obj1.set_name("Moamen");
        obj1.set_email("ashrafmoamen56@gmaill.comm");
        obj1.click_on_signup_btn();
    }

    @And("entering valid data for all mandatory fields plus title and date of birth in the creating account page")
    public void completing_creating_account_process_with_valid_data()
    {
        obj2=new CreateAccount_page(driver);

        obj2.select_title();
        obj2.set_pass("Moamenashraf123456@@");

        obj2.set_day("22");
        obj2.set_month("October");
        obj2.set_year("2000");

        obj2.set_firstName("Moamen");
        obj2.set_lastName("Ashraf");

        obj2.set_address("Gesrelsuez");
        obj2.set_country("United States");
        obj2.set_state("Egypt");
        obj2.set_city("Cairo");

        obj2.set_zipcode("11772");
        obj2.set_mobile_phone("xxxxxxxxxxx");

        obj2.click_on_create_acc_btn();

    }

    @Then("user should be registered successfully and navigated to confirmation page with a button used to complete the process")
    public void confirmation_of_registraion()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body//section//div//b")));
        Assert.assertTrue(driver.findElement(By.xpath("//body//section//div//b")).isDisplayed());

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Continue")));
        driver.findElement(By.linkText("Continue")).click();
    }

    @When("user enter invalid email that has already resgistered before then click on signup button while using a valid name")
    public void signup_with_duplicated_email()
    {
        obj1=new SignUp_page(driver);

        obj1.set_name("Moamen");
        obj1.set_email("ashrafmoamen56@gmail.com");

        obj1.click_on_signup_btn();
    }

    @Then("user shouldn't be registered with an error message appeared")
    public void registeration_failed_with_error_message_appeared()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form/p")));
        Assert.assertTrue(driver.findElement(By.xpath("//form/p")).isDisplayed());
    }

    @When("user enter valid email and password and click on signin button")
    public void Valid_Login()
    {
        obj3=new Login_page(driver);

        obj3.set_email("ashrafmoamen56@gmail.com");
        obj3.set_password("Moamenashraf123456");
        obj3.click_on_signin_btn();
    }

    @Then("user logged in successfully and navigated to home page")
    public void logged_successfully_navigated_to_homepage()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body//div//ul//li//b")));
        String text = driver.findElement(By.xpath("//body//div//ul//li//b")).getText();

        Assert.assertEquals("Moamen",text);
    }

    @When("user enter valid email and invalid password by keeping it empty then click on signin button")
    public void invalid_login_using_valid_email_and_empty_pass()
    {
        obj3=new Login_page(driver);

        obj3.set_email("ashrafmoamen56@gmail.com");
        obj3.set_password("");
        obj3.click_on_signin_btn();
    }

    @Then("user cannot signin and error message should be appeared")
    public void failed_to_login()
    {
        String web_title = driver.getTitle();
        Assert.assertEquals("Automation Exercise - Signup / Login",web_title);
    }

    @Given("user already signed in by using valid data and navigated to home page")
    public void logout()
    {

        Setup_and_Navigation();

        obj3=new Login_page(driver);

        obj3.set_email("ashrafmoamen56@gmail.com");
        obj3.set_password("Moamenashraf123456");
        obj3.click_on_signin_btn();
    }

    @When("user click on Logout top of the home page")
    public void click_on_logout()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body//header//div//ul/li[4]")));
        driver.findElement(By.xpath("//body//header//div//ul/li[4]")).click();
    }

    @Then("user logged out and returned to login page")
    public void Logout()
    {
        String title = driver.getTitle();
        Assert.assertEquals("Automation Exercise - Signup / Login",title);
    }

    @Given("user already signed in and navigated to products page")
    public void login_then_navigated_to_products_page()
    {
        Setup_and_Navigation();
        Valid_Login();
        driver.get("https://automationexercise.com/products");
    }

    @When("user write specific product name in the search field and click on search button")
    public void search_on_specific_product_by_name()
    {
        obj4=new Products_page(driver);

        obj4.search_by_name("Polo");

        obj4.click_on_search_btn();
    }

    @Then("Products should be filtered and products with name have the same name entered by user in search field should only appeared")
    public void filtered_search_appear_with_product_name_matches_with_product_entered_by_user_only_appear()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='title text-center']")));
        String text1 = driver.findElement(By.xpath("//h2[@class='title text-center']")).getText();

        Assert.assertEquals("SEARCHED PRODUCTS",text1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/p")));
        String text2 = driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/p")).getText();

        Assert.assertTrue(text2.contains("Polo"));
    }

    @When("user write incomplete product name like one character for an example in the search field and click on search button")
    public void search_by_incomplete_name()
    {
        obj4=new Products_page(driver);

        obj4.search_by_name("x");

        obj4.click_on_search_btn();
    }

    @Then("Products should be filtered and display products that have this character in their name")
    public void filtered_search()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[@class='title text-center']")));
        String text1 = driver.findElement(By.xpath("//h2[@class='title text-center']")).getText();

        Assert.assertEquals("SEARCHED PRODUCTS",text1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/p")));
        String text2 = driver.findElement(By.xpath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/p")).getText();

        Assert.assertTrue(text2.contains("x"));
    }

    @Given("User signed in and open products page")
    public void signin_then_navigated_to_products_page()
    {
        Setup_and_Navigation();
        Valid_Login();
        driver.get("https://automationexercise.com/products");
    }

    @When("click on men products and select jeans then finally click on View product found below the product")
    public void click_on_view_product()
    {
        obj4=new Products_page(driver);

        obj4.show_categories_of_men();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("JEANS")));
        driver.findElement(By.linkText("JEANS")).click();


        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000)");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("View Product")));
        driver.findElement(By.linkText("View Product")).click();
    }

    @Then("user should be navigated to a new webpage showing the details of the product")
    public void show_details_of_product()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/h2")));
        String name_of_product = driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/h2")).getText();

        Assert.assertEquals("Soft Stretch Jeans",name_of_product);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='btn btn-default cart']")));
        Assert.assertTrue(driver.findElement(By.xpath("//button[@class='btn btn-default cart']")).isDisplayed());
    }

    @Given("user now viewing a specific product details after signing in and click on view product in products page")
    public void signedin_then_navigated_to_products_page_click_on_view_product()
    {
        signin_then_navigated_to_products_page();
        click_on_view_product();
    }

    @When("User enter his name,email, and a feedback message then click on submit button")
    public void add_review()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        driver.findElement(By.id("name")).sendKeys("Moamen");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
        driver.findElement(By.id("email")).sendKeys("ashrafmoamen56@gmail.com");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("review")));
        driver.findElement(By.id("review")).sendKeys("A Very Good Product With High Quality");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-review")));
        driver.findElement(By.id("button-review")).click();
    }

    @Then("His feedback should submitted successfully with a message should be appeared to inform him with that")
    public void feedback_added()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"review-section\"]/div/div/span")));
        Assert.assertTrue(driver.findElement(By.xpath("//*[@id=\"review-section\"]/div/div/span")).isDisplayed());
    }

    @Given("user in products page and click on view product to show details of product")
    public void located_in_details_page_of_product()
    {
        signin_then_navigated_to_products_page();
        click_on_view_product();
    }

    @When("User select a quantity and click on Add to Cart button")
    public void add_to_cart()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quantity")));
        driver.findElement(By.id("quantity")).clear();
        driver.findElement(By.id("quantity")).sendKeys("2");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='btn btn-default cart']")));
        driver.findElement(By.xpath("//button[@class='btn btn-default cart']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("View Cart")));
        driver.findElement(By.linkText("View Cart")).click();
    }

    @Then("Product should be added in the cart")
    public void check_cart()
    {
        WebElement lastrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table//tbody//tr[last()]")));
        List<WebElement> cells = lastrow.findElements(By.tagName("td"));

        String price = cells.get(2).getText();
        Assert.assertEquals("Rs. 799",price);

        String quantity = cells.get(3).getText();
        Assert.assertEquals("2",quantity);

        String total = cells.get(4).getText();
        Assert.assertEquals("Rs. 1598",total);


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Soft Stretch Jeans")));
        String name = driver.findElement(By.linkText("Soft Stretch Jeans")).getText();

        Assert.assertEquals("Soft Stretch Jeans",name);
    }

    @Given("user open cart to show his added products")
    public void open_cart_page()
    {
        signin_then_navigated_to_products_page();
        driver.get("https://automationexercise.com/view_cart");
    }

    @When("user click on x button found in end of row of the product he want to remove")
    public void remove_product_from_cart()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Soft Stretch Jeans")));
        Before_remove = driver.findElement(By.linkText("Soft Stretch Jeans")).getText();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"product-33\"]/td[6]/a")));
        driver.findElement(By.xpath("//*[@id=\"product-33\"]/td[6]/a")).click();
    }

    @Then("product should be removed from cart")
    public void check_cart_after_remove()
    {
        WebElement lastrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table//tbody//tr[last()]")));
        List<WebElement> cells = lastrow.findElements(By.tagName("td"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Winter Top")));
        String After_remove = driver.findElement(By.linkText("Winter Top")).getText();

        Assert.assertNotEquals(Before_remove,After_remove);
    }

    @Given("user already select specific products and them to his cart and open cart page")
    public void prepare_for_checkout()
    {
        signin_then_navigated_to_products_page();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a")));
        driver.findElement(By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a")).click();
    }

    @When("user click on proceed to checkout button in cart page then navigated to checkout page and click on place an order button")
    public void navigate_to_pay()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='btn btn-default check_out']")));
        driver.findElement(By.xpath("//a[@class='btn btn-default check_out']")).click();

        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000)");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Place Order")));
        driver.findElement(By.linkText("Place Order")).click();
    }

    @And("enter payment info like name on card , card number,expiry month and year then click on confirm button in the payment page")
    public void set_pay_info()
    {
        obj5=new Payment_page(driver);

        obj5.set_name_on_card("moamen");
        obj5.set_card_no("123");
        obj5.set_cvc("311");
        obj5.set_exp_month("12");
        obj5.set_exp_year("2027");
        obj5.click_confirm();
    }

    @Then("payment process should be completed and the order is placed successfully and cart is returned empty")
    public void payment_confirmed()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body//section//div//h2//b")));
        Assert.assertTrue(driver.findElement(By.xpath("//body//section//div//h2//b")).isDisplayed());

        driver.get("https://automationexercise.com/view_cart");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//body//section//div//span//b")));
        String text = driver.findElement(By.xpath("//body//section//div//span//b")).getText();

        Assert.assertEquals("Cart is empty!",text);
    }


    @Given("user has valid credentials and logged in")
    public void log_in()
    {
        Setup_and_Navigation();


        obj3=new Login_page(driver);

        obj3.set_email("ashrafmoamen56@gmail.com");
        obj3.set_password("Moamenashraf123456");
        obj3.click_on_signin_btn();

    }

    @When("user finish all scenario run")
    public void complete_scenario()
    {
        driver.get("https://automationexercise.com/products");
        search_on_specific_product_by_name();

        driver.get("https://automationexercise.com/products");
        click_on_view_product();

        add_review();

        add_to_cart();

        remove_product_from_cart();

        navigate_to_pay();

        set_pay_info();

        driver.get("https://automationexercise.com/view_cart");
    }

    @Then("log out")
    public void LOGOUT()
    {
        click_on_logout();
    }

}
