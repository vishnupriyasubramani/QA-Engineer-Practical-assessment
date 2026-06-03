package sauce_demo_automation;
import org.openqa.selenium.By;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class lockedUserLogin {

	public static WebDriver driver;

	public static void flow2() {

	    ChromeOptions options = new ChromeOptions();
	  
	    driver = new ChromeDriver(options);
	    driver.manage().window().maximize();

	  
	    driver.get("https://www.saucedemo.com/");

	  
	    driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
	    driver.findElement(By.id("password")).sendKeys("secret_sauce");

	  
	    driver.findElement(By.id("login-button")).click();

	    String error =
	            driver.findElement(By.tagName("h3")).getText();

	  
	    if(error.equals(" Sorry, this user has been locked out.")) {
	        System.out.println("Locked User Validation Passed");
	    } else {
	        System.out.println("Locked User Validation Failed");
	    }

	   // driver.quit();
	}

	public static void main(String[] args) {

	    flow2();

	}

	}

