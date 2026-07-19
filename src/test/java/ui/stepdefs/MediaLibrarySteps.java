package ui.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import ui.driver.DriverFactory;
import ui.locators.LoginLocator;
import ui.pages.LoginPage;
import ui.pages.MediaLibraryPage;
import utils.ConfigReader;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class MediaLibrarySteps {

    private MediaLibraryPage mediaLibraryPage;

    @Given("the user is logged in and on the media library page")
    public void theUserIsLoggedInAndOnTheMediaLibraryPage() {

        WebDriver driver = DriverFactory.get();

        driver.get(ConfigReader.getProperty("webUrl"));

        boolean loginFormIsDisplayed =
                !driver.findElements(LoginLocator.EMAIL_INPUT).isEmpty();

        if (loginFormIsDisplayed) {
            new LoginPage(driver)
                    .loginAsConfiguredUser();
        }

        mediaLibraryPage = new MediaLibraryPage(driver)
                .open();
    }

    @When("the user clicks the Add New Media button")
    public void theUserClicksTheAddNewMediaButton() {

        mediaLibraryPage.clickAddNewMedia();
    }

    @When("the user uploads a media")
    public void theUserUploadsAMedia() {

        String filePath = Paths.get(
                        "src/test/resources/files/paper submission.jpg"
                )
                .toAbsolutePath()
                .toString();

        String mediaName =
                "Automation Test " + UUID.randomUUID();

        mediaLibraryPage
                .clickAddNewMedia()
                .uploadMedia(filePath)
                .inputMediaName(mediaName)
                .clickSubmit();
    }

    @When("the user opens an existing media")
    public void theUserOpensAnExistingMedia() {

        mediaLibraryPage.openFirstMedia();
    }

    @When("the user updates the media name")
    public void theUserUpdatesTheMediaName() {

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
        );

        String updatedMediaName =
                "Updated Media " + timestamp;

        mediaLibraryPage.updateMediaName(updatedMediaName);
    }

    @When("the user clears the media name")
    public void theUserClearsTheMediaName() {

        mediaLibraryPage.clearMediaName();
    }

    @When("the user clicks Save")
    public void theUserClicksSave() {

        mediaLibraryPage.clickSave();
    }

    @When("the user clicks Delete Media")
    public void theUserClicksDeleteMedia() {

        mediaLibraryPage.clickDeleteMedia();
    }

    @When("the user confirms the media deletion")
    public void theUserConfirmsTheMediaDeletion() {

        mediaLibraryPage.confirmDeleteMedia();
    }

    @Then("the Media Library page is displayed")
    public void theMediaLibraryPageIsDisplayed() {

        Assert.assertTrue(
                mediaLibraryPage.isDisplayed(),
                "Media Library page should be displayed"
        );
    }

    @Then("the Add New Media button is visible")
    public void theAddNewMediaButtonIsVisible() {

        Assert.assertTrue(
                mediaLibraryPage.isAddMediaButtonVisible(),
                "Add New Media button should be visible"
        );
    }

    @Then("the Add New Media modal is displayed")
    public void theAddNewMediaModalIsDisplayed() {

        Assert.assertTrue(
                mediaLibraryPage.isAddMediaModalDisplayed(),
                "Add New Media modal should be displayed"
        );
    }

    @Then("the upload is successful")
    public void theUploadIsSuccessful() {

        Assert.assertTrue(
                mediaLibraryPage.isUploadSuccessful(),
                "Media should be uploaded successfully"
        );
    }

    @Then("the media name is updated successfully")
    public void theMediaNameIsUpdatedSuccessfully() {

        Assert.assertTrue(
                mediaLibraryPage.isUpdateSuccessful(),
                "Media name should be updated successfully"
        );
    }

    @Then("the media is deleted successfully")
    public void theMediaIsDeletedSuccessfully() {

        Assert.assertTrue(
                mediaLibraryPage.isDeleteSuccessful(),
                "Media should be deleted successfully"
        );
    }

    @Then("the error message {string} is displayed")
    public void theErrorMessageIsDisplayed(
            String expectedMessage
    ) {

        String actualMessage =
                mediaLibraryPage.getMediaNameErrorMessage();

        Assert.assertEquals(
                actualMessage,
                expectedMessage,
                "Incorrect media name validation message"
        );
    }
}