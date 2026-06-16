package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        // 1. Configure ChromeOptions for the Jenkins headless environment
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");          // Run without a GUI screen
        options.addArguments("--no-sandbox");            // Bypass OS security model (fixes root user issues)
        options.addArguments("--disable-dev-shm-usage");  // Overcome limited resource problems in Linux VMs
        options.addArguments("--window-size=1920,1080"); // Set a virtual screen resolution

        // 2. Pass the options to the driver
        WebDriver driver = new ChromeDriver(options);
        
        // 3. Execute your test steps
        driver.get("https://www.saucedemo.com/");
        
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        
        // Print statement to confirm success in Jenkins Console Output
        System.out.println("Successfully navigated and logged into SauceDemo!");

        // 4. Always close the browser at the end to prevent hanging background processes
        driver.quit();
    }
}
