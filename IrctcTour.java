package org.ictkerala.irctc;

    	import java.time.Duration;
		import java.util.Set;

		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class IrctcTour {

		    public static void main(String[] args) {
		        WebDriver driver=new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		        driver.get("https://irctctourism.com/");
		        WebElement bus=driver.findElement(By.cssSelector("div[class='Nav-icons BusTickets']"));
		        String parentid=driver.getWindowHandle();
		        bus.click();
		        Set<String> handles=driver.getWindowHandles();
		        for(String id:handles) {
		            if(!id.equals(parentid)) {
		                driver.switchTo().window(id);
		                break;
		            }
		        }
		        System.out.println(driver.getCurrentUrl());
		        WebElement depart=driver.findElement(By.name("departFrom"));
		        depart.sendKeys("Thiruvananthapuram");
		        WebElement going=driver.findElement(By.name("goingTo"));
		        going.sendKeys("Kochi");

		        WebElement search=driver.findElement(By.xpath("/html/body/app-root/ng-component/div[3]/div[2]/div[2]/form/div[4]/button"));
		        search.click();

		    }

		}
	


