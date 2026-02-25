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

public class FileDownloadAutoIT {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub

		String downloadPath = System.getProperty("user.dir");

		ChromeOptions option = new ChromeOptions();

		HashMap<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("download.default_directory", downloadPath);
		chromePrefs.put("profile.default_content_settings.popups", 0);

		option.setExperimentalOption("prefs", chromePrefs);

		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://convertio.co/convert-pdf-to-jpg/");
		driver.findElement(By.xpath("//label[@class='action-label']")).click();
		Thread.sleep(3000);

		// run time class

		Runtime.getRuntime().exec("C:\\Users\\surya\\Downloads\\fileUpload.exe\\");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[class*='btn-primary']")));

		driver.findElement(By.cssSelector("button[class*='btn-primary']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Download']")));
		driver.findElement(By.xpath("//*[text()='Download']")).click();

		Thread.sleep(5000);

		File file = new File(downloadPath + "/Core-Java-for-Automation-Teters.jpg");

		if (file.exists()) {
			System.out.println("The File is Found");
		} else {
			System.out.println("The file is not found");
		}

		driver.quit();

	}

}
