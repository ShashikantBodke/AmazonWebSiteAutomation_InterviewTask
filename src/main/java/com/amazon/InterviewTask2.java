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
import java.util.Set;
import java.util.stream.Collectors;

public class InterviewTask2 {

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
                List<WebElement> productPriceListElement=product.findElements(productPriceLocator);
                String price;
                if(productPriceListElement.size()>0){
                    price=productPriceListElement.get(0).getText();
                }else{
                    price="Not Available";
                }

              //  System.out.println(productName + " : "+price);

                By productLinkLocator=By.xpath(".//a[contains(@class,'a-link-normal')]");
                WebElement productLink=product.findElement(productLinkLocator);

                By addToCartButtonLocator=By.xpath(".//input[@name='submit.addToCart']");
                List<WebElement> addToCartButtonList=product.findElements(addToCartButtonLocator);
                WebElement addToCartButton=null;
                if(!addToCartButtonList.isEmpty()){
                    addToCartButton=addToCartButtonList.get(0);
                }

                Product productPojo = new Product(productName, price, addToCartButton, productLink);
                productPOJOList.add(productPojo);
            }

         //   productPOJOList.forEach(i->System.out.println(i));

//            productPOJOList.stream()
//                    .forEach(i->System.out.println(i.getProductName()+" : "+ i.getPrice()));

              productPOJOList.get(1).getProductLink().click();

            // New Tab for product open in new window
            String parentHandle=driver.getWindowHandle();//Unique identification of the tab which currently handled by webdriver
            System.out.println("Parent Window: "+parentHandle);
            Set<String> allWindowHandles=driver.getWindowHandles();
            String childHandle=null;
            for(String handle:allWindowHandles){
                if(!handle.equalsIgnoreCase(parentHandle)){
                    childHandle=handle;
                }
            }
            System.out.println("Child Window: "+childHandle);



            driver.switchTo().window(childHandle);
            String title= driver.getTitle();
            System.out.println(title);

            By addToCartButtonLocator=By.xpath("//div[@class=\"a-box-group\"]//input[@id=\"add-to-cart-button\"]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButtonLocator)).click();

            By cartCountLocator=By.id("nav-cart-count-container");
            int cartCount=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartCountLocator)).size();
            System.out.println("Total item added in cart: "+cartCount);

        } finally {
            driver.quit();
        }
    }
}
