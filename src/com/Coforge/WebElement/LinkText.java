//count number of links present in Vitamins & Supplements and Print them in sequence order and also count the numbers 
//links present in Vitamins & Supplements
package com.Coforge.WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class LinkText {
	int Total = 0;
	
	@Test
	public void findElementById() {
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://www.hollandandbarrett.com/");
		driver.findElement(By.xpath("//a[@aria-label='Medicines & Healthcare']"));
		driver.findElement(By.linkText("Medicines & Healthcare")).click();
		
		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int linkCount = links.size();
		Total = Total + links.size();
		System.out.println("Number of Links: " + linkCount);
		
		for(int i = 1; i < links.size(); i++) {
			System.out.println(links.get(i).getText());
		}
		
	}
}
