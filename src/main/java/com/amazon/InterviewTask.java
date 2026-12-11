package com.amazon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InterviewTask {

    public static void main(String[] args) {
        ChromeOptions chromeOptions;
        WebDriver driver;
        WebDriverWait wait;

        chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        driver = new ChromeDriver(chromeOptions);
        try {
            driver.get("https://www.amazon.in");
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            By searchTextBoxLocator = By.id("twotabsearchtextbox");
            WebElement searchTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchTextBoxLocator));
            searchTextBox.sendKeys("oppo");

            By searchButtonLocator = By.id("nav-search-submit-button");
            WebElement searchButton = wait.until(ExpectedConditions.visibilityOfElementLocated(searchButtonLocator));
            searchButton.click();

            By productListLocator = By.xpath("//div[@role=\"listitem\"]//div[@data-cy=\"asin-faceout-container\"]");
            List<WebElement> productList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productListLocator));
            System.out.println("Total products on the default page are " + productList.size());

            List<Product> productPOJOList = new ArrayList<Product>();
            for (WebElement product : productList) {
                By productNameLocator = By.tagName("h2");
                WebElement productNameElement = product.findElement(productNameLocator);
                //System.out.println(productNameElement.getText());
                String productName=productNameElement.getText();

                By productPriceLocator=By.xpath(".//span[@class='a-price-whole']");
                WebElement productPriceElement=product.findElement(productPriceLocator);
                String price=productPriceElement.getText();
                System.out.println(productName + " : "+price);

                By productLinkLocator=By.xpath(".//a[contains(@class,'a-link-normal')]");
                WebElement productLink=product.findElement(productLinkLocator);

                By addToCartButtonLocator=By.xpath(".//input[@name='submit.addToCart']");
                WebElement addToCartButton=product.findElement(addToCartButtonLocator);

                Product productPojo = new Product(productName, price, addToCartButton, productLink);
                productPOJOList.add(productPojo);
            }

            productPOJOList.forEach(i->System.out.println(i));

        } finally {
            driver.quit();
        }
    }
}
