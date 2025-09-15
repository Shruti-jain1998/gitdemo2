package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class forcefullyClick {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/a815677/Downloads/chromedriver-win32/chromedriver-win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		String s = driver.getCurrentUrl();
		System.out.println(s);
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		String currentUrl = (String) js.executeScript("return window.location.href;");
		System.out.println(currentUrl);

	}

}
