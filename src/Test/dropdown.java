package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/a815677/Downloads/chromedriver-win32/chromedriver-win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement ele=driver.findElement(By.xpath("//legend[text()='Web Table Fixed header']"));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)", ele);

	}

}
