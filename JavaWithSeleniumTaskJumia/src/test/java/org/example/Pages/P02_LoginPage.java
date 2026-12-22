package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.example.StepDefinition.Hooks.driver;

public class P02_LoginPage extends BasePage{
    public P02_LoginPage() {
        super(driver);
    }

    public WebElement passwordLoginButton(){
        By passwordLoginButton=By.xpath("//div/div[3]/label/input");
        return driver.findElement(passwordLoginButton);
    }
    public WebElement loginButton(){
        By loginButton=By.id("loginButton");
        return driver.findElement(loginButton);
    }
    public WebElement supermarket(){
        By supermarket=By.xpath("//span[contains(.,'Supermarket')]");
        return driver.findElement(supermarket);
    }
    public WebElement bakery(){
        By bakery=By.xpath("//a[contains(.,'Bakery')]");
        return driver.findElement(bakery);
    }
    public void addToCart(){
        Actions actions=new Actions(driver);
        List<String> productNames = new ArrayList<>();
//        actions.sendKeys(Keys.PAGE_DOWN).build().perform();
        WebElement addButton = driver.findElement(By.xpath("(//article//button[@type=\"button\"])[6]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addButton);
        ((JavascriptExecutor) driver).executeScript("window.scrollTo( 0,200);");
        for (int i = 1; i <= 3; i++) {
            if(i!=2){
            WebElement addToCartButton = driver.findElement(By.xpath("(//article//button[@type=\"button\"])["+i+"]"));
            actions.moveToElement(addToCartButton).build().perform();
            waitToBeClickable(addToCartButton,10);
            click(addToCartButton);
                SoftAssert softAssert=new SoftAssert();
                softAssert.assertTrue(successfullyAddedMessage().isDisplayed());
                WebElement closeMessageButton=driver.findElement(By.xpath("//button[@class=\"close\"]"));
                click(closeMessageButton);
                // wait for the "added" toast to go away instead of sleeping a fixed 2 seconds
                new WebDriverWait(driver, Duration.ofSeconds(10)).until(
                        ExpectedConditions.invisibilityOfElementLocated(successMessageLocator()));

            WebElement product=driver.findElement(By.xpath("(//article//button[@type=\"button\"])["+i+"]/parent::*/parent::*/preceding-sibling::*"));
            String name=product.getAttribute("data-name");
            productNames.add(name);

            }
        }
        click(shoppingCart());
        String firstItem=driver.findElement(By.xpath("(//h3)[1]")).getText();
        String secondItem=driver.findElement(By.xpath("(//h3)[2]")).getText();
        SoftAssert softAssert=new SoftAssert();
        softAssert.assertTrue(productNames.contains(firstItem));
        softAssert.assertTrue(productNames.contains(secondItem));

    }

    private By successMessageLocator(){
        return By.xpath("//aside[@class=\"noti\" and contains(.,'Product added successfully')]");
    }
    public WebElement successfullyAddedMessage(){
        return driver.findElement(successMessageLocator());
    }

    public double getExpectedItemsPrice(){
        double subtotal = 0.0;
        for (int i = 1; i <= 2; i++) {
            WebElement priceElement = driver.findElement(By.xpath("(//div[@class='prc'])["+i+"]"));

            String priceText = priceElement.getText().replace("EGP ", "");
            double price = Double.parseDouble(priceText);
            subtotal += price;
        }
        return subtotal;
    }

    public WebElement shoppingCart(){
        By shoppingCart=By.id("ci");
        return driver.findElement(shoppingCart);
    }
    public WebElement actualSubtotalPrice(){
        By subtotalElement =By.xpath("//div[@class='__ps-to-header -ptm']//p[contains(text(), 'Subtotal')]/following-sibling::p[@class='-fs20 -plm -tar']");
        return driver.findElement(subtotalElement);
    }
    public double actualSubtotalPriceValue(){
        String subtotalText = actualSubtotalPrice().getText();
        return Double.parseDouble(subtotalText.replaceAll("[^0-9.]", ""));
    }



}
