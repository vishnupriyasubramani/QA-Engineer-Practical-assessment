package sauce_demo_automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ValidLoginandCheckout {
	
public static WebDriver driver;

public static void flow1() throws InterruptedException {

    ChromeOptions options = new ChromeOptions();
    options.addArguments("incognito");

    driver = new ChromeDriver(options);
    driver.manage().window().maximize();

    
    driver.get("https://www.saucedemo.com/");

    
    driver.findElement(By.id("user-name")).sendKeys("standard_user");
    driver.findElement(By.id("password")).sendKeys("secret_sauce");
    driver.findElement(By.id("login-button")).click();

    Thread.sleep(2000);

    
    driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

    
    driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

    Thread.sleep(2000);

    
    driver.findElement(By.className("shopping_cart_link")).click();

    Thread.sleep(2000);

    
    String product1 = driver.findElement(By.xpath("//*[text()='Sauce Labs Backpack']")).getText();
    String product2 = driver.findElement(By.xpath("//*[text()='Sauce Labs Bike Light']")).getText();

    if (product1.equals("Sauce Labs Backpack") &&
        product2.equals("Sauce Labs Bike Light")) {

        System.out.println("Products verified successfully");
    }

 
    driver.findElement(By.id("checkout")).click();

    Thread.sleep(2000);

  
    driver.findElement(By.id("first-name")).sendKeys("Test");
    driver.findElement(By.id("last-name")).sendKeys("User");
    driver.findElement(By.id("postal-code")).sendKeys("600001");

    driver.findElement(By.id("continue")).click();

    Thread.sleep(2000);

  
    driver.findElement(By.id("finish")).click();

    Thread.sleep(2000);

  
    String message =
            driver.findElement(By.className("complete-header")).getText();

    if (message.equals("Thank you for your order!")) {
        System.out.println("Order Completed Successfully");
    } else {
        System.out.println("Order Failed");
    }

    Thread.sleep(3000);

  //  driver.quit();
}


public static void main(String[] args) throws InterruptedException {

    flow1();

}


}
