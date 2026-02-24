package org.github.evermore;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.logging.Logger;


public class Orchestrator {
    private final WebDriver driver;
    private static final Logger LOGGER = Logger.getLogger(Orchestrator.class.getName());

    public static String URL = "https://web.whatsapp.com/";

    public Orchestrator(EdgeOptions options) {
        this.driver = new EdgeDriver(options);
    }

    public void replyLatestAndExit(Agent agent, String sendTo) throws InterruptedException {
        this.driver.get(URL);
        this.driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10L));
        wait.until(driver -> driver.findElement(By.xpath("//span[@title='Mom']")));

        try {
            WebElement contact = driver.findElement(By.xpath(String.format("//span[@title='%s']", sendTo)));
            contact.click();
            LOGGER.info("Contact card clicked");
            Thread.sleep(5000);
            List<WebElement> msg = driver.findElements(By.cssSelector("div.message-in"));
            LOGGER.info("Found message in");
            if (!msg.isEmpty()) {
                WebElement last = msg.getLast();
                WebElement txtSpan = last.findElement(By.cssSelector("span[data-testid='selectable-text']"));
                LOGGER.info("Found last text bubble with text: " + txtSpan.getText());

                WebElement txtBox = driver.findElement(By.xpath("//div[starts-with(@aria-label, 'Type to')]"));
                txtBox.sendKeys(agent.generateResponse(txtSpan.getText()));
                LOGGER.info("Entered response");

                WebElement sendBtn = driver.findElement(By.xpath("//button[starts-with(@aria-label, 'Send')]"));
                sendBtn.click();
                LOGGER.info("Completed response");
            } else {
                LOGGER.severe("Empty message list");
            }
        } catch (NoSuchElementException e) {
            LOGGER.severe("NoSuchElementException thrown: " + e);
        } finally {
            Thread.sleep(5000);
            driver.quit();
        }
    }
}
