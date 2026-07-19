package ui.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ui.locators.MediaLibraryLocator;
import utils.ConfigReader;

import java.time.Duration;

public class MediaLibraryPage extends BasePage {

    public static final String MEDIA_PATH = "/admin/media";

    public MediaLibraryPage(WebDriver driver) {
        super(driver);
    }

    public MediaLibraryPage open() {

        driver.get(baseUrlRoot() + MEDIA_PATH);

        try {
            longWait().until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_BUTTON
                    )
            );
        } catch (Exception exception) {

            driver.navigate().refresh();

            longWait().until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_BUTTON
                    )
            );
        }

        return this;
    }

    public boolean isDisplayed() {

        return driver.getCurrentUrl().contains(MEDIA_PATH)
                && isPresent(MediaLibraryLocator.ADD_MEDIA_BUTTON);
    }

    public boolean isAddMediaButtonVisible() {

        return isPresent(MediaLibraryLocator.ADD_MEDIA_BUTTON);
    }

    public MediaLibraryPage clickAddNewMedia() {

        WebElement addMediaButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.ADD_MEDIA_BUTTON
                )
        );

        scrollToElement(addMediaButton);
        javascriptClick(addMediaButton);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.ADD_MEDIA_MODAL
                )
        );

        return this;
    }

    public boolean isAddMediaModalDisplayed() {

        return isPresent(MediaLibraryLocator.ADD_MEDIA_MODAL);
    }

    public MediaLibraryPage uploadMedia(String filePath) {

        WebElement fileInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        MediaLibraryLocator.UPLOAD_FILE
                )
        );

        fileInput.sendKeys(filePath);

        return this;
    }

    public MediaLibraryPage inputMediaName(String mediaName) {

        WebElement mediaNameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.MEDIA_NAME
                )
        );

        mediaNameInput.clear();
        mediaNameInput.sendKeys(mediaName);

        return this;
    }

    public MediaLibraryPage clickSubmit() {

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.SUBMIT_BUTTON
                )
        );

        scrollToElement(submitButton);
        javascriptClick(submitButton);

        return this;
    }

    public MediaLibraryPage openFirstMedia() {

        WebElement firstMedia = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.FIRST_MEDIA
                )
        );

        scrollToElement(firstMedia);
        javascriptClick(firstMedia);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.DETAIL_MODAL
                )
        );

        return this;
    }

    public MediaLibraryPage updateMediaName(String mediaName) {

        WebElement mediaNameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.MEDIA_NAME
                )
        );

        mediaNameInput.clear();
        mediaNameInput.sendKeys(mediaName);

        return this;
    }

    public MediaLibraryPage clearMediaName() {

        WebElement mediaNameInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.MEDIA_NAME
                )
        );

        scrollToElement(mediaNameInput);

        mediaNameInput.click();

        // Lebih aman untuk input React daripada input.clear()
        mediaNameInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        mediaNameInput.sendKeys(Keys.BACK_SPACE);

        wait.until(driver ->
                mediaNameInput.getAttribute("value") != null
                        && mediaNameInput.getAttribute("value").isEmpty()
        );

        return this;
    }

    public MediaLibraryPage clickSave() {

        WebElement mediaNameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.MEDIA_NAME
                )
        );

        String currentValue = mediaNameInput.getAttribute("value");

        System.out.println(
                "Media name before Save: [" + currentValue + "]"
        );

        WebElement saveButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.SAVE_BUTTON
                )
        );

        scrollToElement(saveButton);
        javascriptClick(saveButton);

        return this;
    }

    public MediaLibraryPage clickDeleteMedia() {

        WebElement deleteButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.DELETE_MEDIA_BUTTON
                )
        );

        scrollToElement(deleteButton);
        javascriptClick(deleteButton);

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.DELETE_CONFIRMATION_MODAL
                )
        );

        return this;
    }

    public MediaLibraryPage confirmDeleteMedia() {

        WebElement confirmButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        MediaLibraryLocator.CONFIRM_DELETE_BUTTON
                )
        );

        javascriptClick(confirmButton);

        return this;
    }

    public boolean isUploadSuccessful() {

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_MODAL
                    )
            );

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_BUTTON
                    )
            ).isDisplayed();

        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isUpdateSuccessful() {

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            MediaLibraryLocator.DETAIL_MODAL
                    )
            );

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_BUTTON
                    )
            ).isDisplayed();

        } catch (Exception exception) {
            return false;
        }
    }

    public boolean isDeleteSuccessful() {

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            MediaLibraryLocator.DELETE_CONFIRMATION_MODAL
                    )
            );

            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            MediaLibraryLocator.DETAIL_MODAL
                    )
            );

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            MediaLibraryLocator.ADD_MEDIA_BUTTON
                    )
            ).isDisplayed();

        } catch (Exception exception) {
            return false;
        }
    }

    public String getMediaNameErrorMessage() {

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        MediaLibraryLocator.MEDIA_NAME_ERROR
                )
        );

        return errorMessage.getText().trim();
    }

    private void scrollToElement(WebElement element) {

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );
    }

    private void javascriptClick(WebElement element) {

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                element
        );
    }

    private WebDriverWait longWait() {

        return new WebDriverWait(
                driver,
                Duration.ofSeconds(60)
        );
    }

    private String baseUrlRoot() {

        String webUrl = ConfigReader.getProperty("webUrl");

        return webUrl.replaceAll("/login/?$", "");
    }
}