                                           package homepage.register;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Signup {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
driver.manage().window().maximize();
driver.get("https://holymicro.com");
driver.findElement(By.xpath("//*[@id=\"dialog_close_e\"]")).click();
driver.findElement(By.xpath("/html/body/div[7]/header/div/div/div[1]/div[2]/nav/ul/li[6]/a")).click();
/*
 * driver.findElement(By.id("input-email")).sendKeys(
 * "sudhisuresh_2445@spectrum.net.in");
 * driver.findElement(By.id("input-password")).sendKeys("123456789");
 * driver.findElement(By.xpath(
 * "/html/body/div[2]/div/div/div/div[2]/div/form/input")).click();
 */
driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[1]/div/a[3]")).click();
driver.findElement(By.id("input-firstname")).sendKeys("Joel");
driver.findElement(By.id("input-lastname")).sendKeys("Joseph");
driver.findElement(By.id("input-email")).sendKeys(generateNewEmail());
driver.findElement(By.id("input-telephone")).sendKeys("1234567890");
driver.findElement(By.id("input-password")).sendKeys("1234567890");

	}
	public static String generateNewEmail() { 
		
       return new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "") + "@gmail.com";
}
}
