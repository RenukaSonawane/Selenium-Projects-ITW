package com.itw.fanfirst;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Fanfirst {

	public static void main(String[] args) throws InterruptedException {
    WebDriver driver = new ChromeDriver();
     driver.get("https://gobananas.fansfirst.us/staging/");
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));   
     driver.navigate().refresh();
     
    // WebElement  element = driver.findElement(By.xpath("(//a[contains(text(),'Login')])[1]"));
	 
     wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[contains(text(),'Login')])[1]"))).click();
     Thread.sleep(20);
     //element.click();
     //WebElement  element = driver.findElement(By.xpath("(//a[contains(text(),'Login')])[1]"));
    	 //element.click();
	}

}
////button[contains (@class,'navbar-toggler')]