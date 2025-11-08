package com.yatra.automation;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class YatraAutomationScript {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions chromeOptions = new ChromeOptions();

		chromeOptions.addArguments("--disable-notifications"); // This is added to disable the notification in Chrome
		WebDriver driver = new ChromeDriver(chromeOptions); // What is webdriver ? and what is chrome driver ?
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		// Launch the browser
		driver.get("https://www.yatra.com/");
		driver.manage().window().maximize(); // For to maximize the browser

		WebElement LoginNotification = driver.findElement(By.xpath("//p[text()=\"Login or Create an Account\"]"));
		By CrossElementLocator = By.xpath("(//img[@alt=\"cross\" and @style=\"color: transparent;\"])[1]");

		if (LoginNotification.isDisplayed()) {
			driver.findElement(CrossElementLocator).click();
		}

		By DepartureDateLocator = By.xpath("//div[@aria-label=\"Departure Date inputbox\" and @role=\"button\"]");
		WebElement DepartureDateButton = wait.until(ExpectedConditions.elementToBeClickable(DepartureDateLocator));
		DepartureDateButton.click();

		By calenderMonthsLocator = By.xpath("//div[@class=\"react-datepicker__month-container\"]");
		List<WebElement> calenderMonthsWebElemetList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(calenderMonthsLocator));

		WebElement currentMonthCalender = calenderMonthsWebElemetList.get(0);
		WebElement nextMonthCalender = calenderMonthsWebElemetList.get(1);
		Thread.sleep(2000);

		By priceLocator = By.xpath(".//span[contains(@class,\"custom-day-content \")]"); // The reason for using dot is
																							// for to chain the locators
		List<WebElement> currentMonthPrices = currentMonthCalender.findElements(priceLocator);
		List<WebElement> nextMonthPrices = nextMonthCalender.findElements(priceLocator);
		
		int lowestPriceForCurrentMonth = Integer.MAX_VALUE; // will give a variable with maximum integer value
		int lowestPriceForNextMonth = Integer.MAX_VALUE;
		WebElement PriceElementCM = null;
		WebElement PriceElementNM = null;
		
		for (WebElement date : currentMonthPrices) {
			String Price = date.getText();
			if(Price.length()>0) {
			Price = Price.replace("₹", "").replace(",", "");
			int intPrice = Integer.parseInt(Price);
			if(intPrice<lowestPriceForCurrentMonth) {
				lowestPriceForCurrentMonth = intPrice;
				PriceElementCM = date;
				}
			}
		}
		WebElement CurrentMonthDateElement = PriceElementCM.findElement(By.xpath(".//../.."));
		String DateOfLowestPriceForCurrentMonth = CurrentMonthDateElement.getAttribute("aria-label");
		System.out.println("Lowest Price for the Current Month is "+" "+lowestPriceForCurrentMonth + " For the Date  "+ DateOfLowestPriceForCurrentMonth);
		
		for (WebElement date : nextMonthPrices) {
			String Price = date.getText();
			if(Price.length()>0) {
			Price = Price.replace("₹", "").replace(",", "");
			int intPrice = Integer.parseInt(Price);
			if(intPrice<lowestPriceForNextMonth) {
				lowestPriceForNextMonth = intPrice;
				PriceElementNM = date;
				}
			}
		}
		WebElement NextMonthDateElement = PriceElementNM.findElement(By.xpath(".//../.."));
		String DateOfLowestPriceForNextMonth = NextMonthDateElement.getAttribute("aria-label");
		System.out.println("Lowest Price for the Next  Month is "+" "+lowestPriceForNextMonth+"  For the Date " + DateOfLowestPriceForNextMonth);
		// driver.close();

		if(lowestPriceForCurrentMonth<lowestPriceForNextMonth) {
			System.out.println("The Lowest price of both the two months is RS"+ lowestPriceForCurrentMonth);
		}
		else if(lowestPriceForCurrentMonth==lowestPriceForNextMonth) {
			System.out.println("The price of both the two months is same, That is RS"+ lowestPriceForCurrentMonth);
		}
		else {
			System.out.println("The Lowest price of both the two months is RS"+ lowestPriceForNextMonth);
		}
	}

}
