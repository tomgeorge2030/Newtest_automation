package pageobjects;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.AssertJUnit;

import resources.Base;

public class Signinpage extends Base {

	private Logger LOGGER = LogManager.getLogger(Signinpage.class);
	private WebDriver driver;
	private WebDriverWait wait;
	private Properties prop;

	public Signinpage(WebDriver driver) throws Exception {
		this.driver = driver;
		prop = new Properties();
		PageFactory.initElements(driver, this);

		String propPath = System.getProperty("user.dir") + "/src/main/java/resources/dataproperties";
		FileInputStream fis = new FileInputStream(propPath);
		prop.load(fis);

		initializeWait();
	}

	private void initializeWait() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	@FindBy(xpath = "//input[@placeholder='Username']")
	private WebElement emailField;

	@FindBy(xpath = "//input[@placeholder='Password']")
	private WebElement passwordField;

	@FindBy(xpath = "//button[normalize-space()='Login']")
	private WebElement signinButton;

	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	private WebElement userPasswordError;

	@FindBy(xpath = "//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']")
	private WebElement emailPhoneNoRequiredError;

	public void enterValidEmail() {
		wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(prop.getProperty("Admin_email_address"));
		LOGGER.info("User enters valid email address");
	}

	public void emailField() {
		wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(prop.getProperty("Supervisor_email_address"));
		LOGGER.info("Supervisor enters valid email address");
	}

	public void enterInvalidEmail() {
		wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys(prop.getProperty("INV_email_address"));
	}

	public void clickEmailField() {
		wait.until(ExpectedConditions.visibilityOf(emailField)).click();
	}

	public void enterValidPassword() {
		wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(prop.getProperty("Admin_password"));
		LOGGER.info("User enters valid password");
	}

	public void clickPasswordField() {
		wait.until(ExpectedConditions.visibilityOf(passwordField)).click();
	}

	public void enterInvalidPassword() {
		wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(prop.getProperty("INV_password"));
	}

	public void enterInvalidPasswordWithoutUpperCharacter() {
		wait.until(ExpectedConditions.visibilityOf(passwordField))
				.sendKeys(prop.getProperty("INVpassword_withoutupper_character"));
	}

	public void enterInvalidPasswordShortCharacter() {
		wait.until(ExpectedConditions.visibilityOf(passwordField))
				.sendKeys(prop.getProperty("INVpassword_short_character"));
	}

	public void enterInvalidPasswordWithoutSpecialCharacter() {
		wait.until(ExpectedConditions.visibilityOf(passwordField))
				.sendKeys(prop.getProperty("INVpassword_withoutspl_character"));
	}

	public void enterPasswordWithoutNumber() {
		wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys(prop.getProperty("INV_withoutNO_password"));
	}

	public void clickSignInButton() {
		wait.until(ExpectedConditions.elementToBeClickable(signinButton)).click();
		LOGGER.info("User clicks on signin button");
	}

	public void checkUserPasswordErrorDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(userPasswordError));
		AssertJUnit.assertTrue(userPasswordError.isDisplayed());
		LOGGER.info("User got an invalid username and password error message");
	}

	@FindBy(xpath = "//h6[normalize-space()='Dashboard']")
	private WebElement Dashboard_display;

	public void checkDashboardDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(Dashboard_display));
		AssertJUnit.assertTrue(Dashboard_display.isDisplayed());
		LOGGER.info("user got signed in successfully");
	}

	public void checkEmailRequiredErrorDisplayed() {
		wait.until(ExpectedConditions.visibilityOf(emailPhoneNoRequiredError)).isDisplayed();
		LOGGER.info("User has got the emailphoneNo_required_error");
	}
}
