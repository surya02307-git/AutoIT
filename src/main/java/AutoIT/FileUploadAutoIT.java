package AutoIT;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUploadAutoIT {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String downloadPath = System.getProperty("user.dir");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://convertio.co/convert-pdf-to-jpg/");
		driver.findElement(By.xpath("//label[@class='action-label']")).click();
		Thread.sleep(3000);

		// run time class

		Runtime.getRuntime().exec("C:\\Users\\surya\\Downloads\\fileUpload.exe\\");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[class*='btn-primary']")));

		driver.findElement(By.cssSelector("button[class*='btn-primary']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Conversion completed!']")));

		System.out.println(driver.findElement(By.xpath("//*[text()='Conversion completed!']")).getText());

		driver.quit();

	}

}
