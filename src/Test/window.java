package Test;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class window {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/a815677/Downloads/chromedriver-win32/chromedriver-win32/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		String parent_id=driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.amazon.com/");
		String child_id=driver.getWindowHandle();
	Set<String> windowhandle=	driver.getWindowHandles();
	for(String id: windowhandle) {
		driver.switchTo().window(child_id).close();
		break;
	}

	}

}
