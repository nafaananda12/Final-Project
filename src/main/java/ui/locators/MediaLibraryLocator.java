package ui.locators;

import org.openqa.selenium.By;

public class MediaLibraryLocator {

    private MediaLibraryLocator() {
    }

    public static final By MEDIA_LIBRARY_MENU =
            By.id("layout-desktop-menu-item-link-medialibrary");

    public static final By ADD_MEDIA_BUTTON =
            By.xpath("(//button[normalize-space()='Add New Media'])[1]");

    public static final By ADD_MEDIA_MODAL =
            By.cssSelector(".chakra-modal__body");

    public static final By DETAIL_MODAL =
            By.cssSelector(".chakra-modal__body");

    public static final By UPLOAD_FILE =
            By.cssSelector(".chakra-modal__body input[type='file']");

    public static final By MEDIA_NAME =
            By.id("title");

    /*
     * Dibuat lebih fleksibel karena pesan bisa berada di p, div, span,
     * atau memiliki spasi tambahan.
     */
    public static final By MEDIA_NAME_ERROR =
            By.xpath(
                    "//*[normalize-space(text())='Please fill Media Name field']"
            );

    public static final By SUBMIT_BUTTON =
            By.xpath(
                    "//div[contains(@class,'chakra-modal__body')]"
                            + "//button[normalize-space()='Add New Media']"
            );

    public static final By FIRST_MEDIA =
            By.cssSelector(".css-4g6ai3 > .chakra-stack");

    public static final By SAVE_BUTTON =
            By.xpath("//button[normalize-space()='Save']");

    public static final By DELETE_MEDIA_BUTTON =
            By.xpath(
                    "//button[contains(normalize-space(.),'Delete Media')]"
            );

    public static final By DELETE_CONFIRMATION_MODAL =
            By.xpath(
                    "//section[@role='dialog']"
                            + "[.//*[contains(normalize-space(.),'Delete Media')]]"
            );

    public static final By CONFIRM_DELETE_BUTTON =
            By.xpath(
                    "//section[@role='dialog']"
                            + "//button[normalize-space()='Yes, Delete']"
            );
}