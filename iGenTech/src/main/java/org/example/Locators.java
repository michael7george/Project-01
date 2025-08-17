package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/"); // 1. Navigate to the website
        Thread.sleep(3000);
        // 2. Login using: Username: Admin .. Password: admin123:
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
        Thread.sleep(3000); // must change to ((wait))
        // 3. Click on the Admin tab in the left-side menu:
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a")).click();
        Thread.sleep(3000); //waiting for the table to load

        // 4. Capture number of records:
        WebElement recordLabel = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span"));
        String text = recordLabel.getText(); // e.g., "5 Records Found"
        int recordCount = Integer.parseInt(text.replaceAll("\\D+", ""));
        System.out.println("Record Count: " + recordCount);

        // 5. Click on Add button and fill in required user data
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            // Wait for the Add button to be visible and clickable
        By addButtonLocator = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
        wait.until(ExpectedConditions.visibilityOfElementLocated(addButtonLocator));
        wait.until(ExpectedConditions.elementToBeClickable(addButtonLocator));
        driver.findElement(addButtonLocator).click();
        Thread.sleep(2000);
            //user role
        driver.findElement(By.className("oxd-select-text--after")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Admin']")).click();
            //Status
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[2]")).click();
        driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Enabled']")).click();
            //username, password, confirm password
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input")).sendKeys("michaelhanna");
        driver.findElement(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div.oxd-grid-item.oxd-grid-item--gutters.user-password-cell > div > div:nth-child(2) > input")).sendKeys("Password@2025");
        driver.findElement(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div:nth-child(2) > div > div:nth-child(2) > input")).sendKeys("Password@2025");
            //employee name:
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            // typing a part from name to get suggestions
        WebElement empNameInput = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Type for hints...']")));
        empNameInput.click();
        empNameInput.sendKeys("Ravi");
             // waiting suggestion list to be loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listbox']//span[contains(text(),'Ravi M B')]")));
            // choosing suggestion from the list
        List<WebElement> suggestions = driver.findElements(
                By.xpath("//div[@role='listbox']//span"));
        Actions actions = new Actions(driver);
        for (WebElement suggestion : suggestions) {
            if (suggestion.getText().trim().equalsIgnoreCase("Ravi M B")) {
                actions.moveToElement(suggestion).click().perform();
                break;
            }
        }
        Thread.sleep(2000);
        //6. click save
        driver.findElement(By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space")).click();
        Thread.sleep(2000);

        //7. Verify that the number of records increased by 1
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement recordLabel2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")));
        String text2 = recordLabel2.getText(); // e.g., "6 Records Found"
        int recordCount2 = Integer.parseInt(text2.replaceAll("\\D+", ""));
        System.out.println("New Record Count: " + recordCount2);
        if (recordCount2 == recordCount) {
            System.out.println("Record did not increase");
        } else if (recordCount2 == recordCount + 1) {
            System.out.println("Record increased by 1");
        } else {
            System.out.println("something went wrong");
        }

        //8. Search by the newly created username
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")).sendKeys("michaelhanna");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")).click();
        Thread.sleep(1500);

        //9. Delete the user
            // Click the checkbox next to the user
        WebElement userCheckbox = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div[1]/div/div/label/span/i"));
        userCheckbox.click();
            // Click the Delete icon (trash bin)
        WebElement deleteIcon = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div/div/div[6]/div/button[1]"));
        deleteIcon.click();
            // Confirm the deletion in the popup
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement confirmDeleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"app\"]/div[3]/div/div/div/div[3]/button[2]")));
        confirmDeleteButton.click();
            // Wait for success toast or updated table
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[3]")));
        System.out.println("User deletion confirmed");
        Thread.sleep(2500);
        driver.navigate().refresh();

        //10.  Verify that the number of records decreased by 1
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement recordLabel3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[2]/div/span")));
        String text3 = recordLabel3.getText();
        int recordCount3 = Integer.parseInt(text3.replaceAll("\\D+", ""));
        System.out.println("New Record Count: " + recordCount3);
        if (recordCount3 == recordCount2) {
            System.out.println("Record did not decrease");
        } else if (recordCount3 == (recordCount2 - 1)) {
            System.out.println("Record decreased by 1");
        } else {
            System.out.println("something went wrong");
        }

        driver.quit();
    }
}