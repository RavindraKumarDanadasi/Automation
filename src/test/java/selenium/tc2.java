package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class tc2 {
	WebDriver driver;
		@Test
	    public void sampleTest() {
	        System.out.println("TestNG is running!");
	 
		WebDriver driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com");
		String Title=driver.getTitle();
		{
			System.out.println("Title is:"+Title);
		} 
		if(Title.equals("Youtube")){
			System.out.println("test is passed");
			driver.quit();
		}
			}
	
	
	}


