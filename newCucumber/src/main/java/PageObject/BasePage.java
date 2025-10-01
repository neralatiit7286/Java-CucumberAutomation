package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class BasePage {

	public static WebDriver driver = null;

	InformationData info = new InformationData();
	SystemConfig config = new SystemConfig();

	public void openBrowser() {
		System.out.println("Opening Page");
		System.getProperty(config.BROWSER_API, config.GET_PROPERTY_DRIVER_LOCATION);
		System.setProperty(config.BROWSER_API, config.GET_PROPERTY_DRIVER_LOCATION);

		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
	}

	public void goToWebsite() throws InterruptedException {
		driver.get("https://demoqa.com/automation-practice-form");
	}

	public void enterDetails() {
		sendText("//*[@id='firstName']", info.FNAME);
		sendText("//*[@id='lastName']", info.LNAME);
		sendText("//*[@id='userEmail']", info.EMAIL);
		clickRadioButton("//*[@class='custom-control custom-radio custom-control-inline']");
		sendText("//*[@id='userNumber']", info.MOBILE_NUMBER);
		clickElement("//*[@class='subjects-auto-complete__value-container subjects-auto-complete__value-container--is-multi css-1hwfws3']");
		sendText("//*[@id='subjectsInput']", info.SUBJECTS);
		clickElement("//*[@id='react-select-2-option-0']");
		clickElement("//*[@id='dateOfBirthInput']");
		selectDateOfBirth();
		clickRadioButton("(//*[@class='custom-control custom-checkbox custom-control-inline'])[3]");
		uploadAnImage("//*[@id='uploadPicture']", "C:/Users/neral/Pictures/Screenshots/Screenshot 2025-09-24 180721.png");
		sendText("//*[@id='currentAddress']", info.ADDRESS);
		driver.findElement(By.id("state")).click();
		clickElement("//*[contains(text(), 'NCR')]");
		driver.findElement(By.id("city")).click();
		clickElement("//*[contains(text(), 'Delhi')]");
		clickElement("//*[@id='submit']");
	}

	public void uploadAnImage(String xpath, String photoLocation) {
		WebElement we = driver.findElement(By.xpath(xpath));
		we.sendKeys(photoLocation);
	}

	public void clickRadioButton(String xpath) {
		WebElement we = driver.findElement(By.xpath(xpath));

		if(!we.isSelected()) {
			we.click();
		}
	}

	public void selectDateOfBirth() {
		WebElement dropMonth = driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"));
		WebElement dropYear = driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"));

		Select selectMonth = new Select(dropMonth);
		selectMonth.selectByVisibleText("July");

		Select selectYear = new Select(dropYear);
		selectYear.selectByVisibleText("1991");
		clickElement("//*[@class='react-datepicker__day react-datepicker__day--027 react-datepicker__day--weekend']");

	}

	public void check_details() {
		String[] data = {info.FNAME, info.LNAME, info.EMAIL, info.GENDER, info.MOBILE_NUMBER, info.DOB, info.SUBJECTS, info.HOBBIES, info.ADDRESS, info.STATE, info.CITY};

		int counter = driver.findElements(By.xpath("//*[@class='table table-dark table-striped table-bordered table-hover']/tbody/tr")).size();
		System.out.println("Number : " + counter);


		for(int i=1; i<=data.length-1; i++) {
			WebElement we = driver.findElement(By.xpath("(//*[contains(text(), '"+data[i]+"')])[1]"));

			if(we.isDisplayed()) {
				System.out.println(we.getText()+ " IS PRESENT");
				//				Assert.assertTrue(true, "Element is present");
			}else {
				System.out.println(we+ " IS MISSING");
				//				Assert.fail("Element is not present");
			}
		}
	}

	public void navigateToWebTablesPage() {
		clickElement("//div[contains(text(), 'Elements')]");
		clickElement("//*[contains(text(), 'Web Tables')]");
	}

	public void userAddsAnEntry() {
		clickElement("//*[@id='addNewRecordButton']");
		sendText("//*[@id='firstName']", info.FNAME);
		sendText("//*[@id='lastName']", info.LNAME);
		sendText("//*[@id='userEmail']", info.EMAIL);
		sendText("//*[@id='age']", info.AGE);
		sendText("//*[@id='salary']", info.SALARY);
		sendText("//*[@id='department']", info.DEPARTMENT);
		clickElement("//*[@id='submit']");
	}

	public void verifyAddedData() {
		int rowNumber = driver.findElements(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../../div[@class='rt-tr -even']/div")).size();

		for(int i=1;i<=rowNumber;i++) {
			WebElement we = driver.findElement(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../../div[@class='rt-tr -even']/div["+i+"]"));
			String val = driver.findElement(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../../div[@class='rt-tr -even']/div["+i+"]")).getText();

			if(we.isDisplayed()) {
				//				Assert.assertTrue(true, "Element is present");
			}else {
				//				Assert.fail("Element is not present");
			}
		}
	}

	public void editEntry() {
		driver.findElement(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../../div[@class='rt-tr -even']/div/div/span[@title='Edit']")).click();
		System.out.println("Editing");
		driver.findElement(By.xpath("//*[@id='department']")).clear();
		driver.findElement(By.xpath("//*[@id='department']")).sendKeys("Automation");
		driver.findElement(By.xpath("//*[@id='submit']")).click();
	}

	public void verifyEditedData() {
		String newDepartment = driver.findElement(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../div[6]")).getText();

		if(newDepartment.contentEquals("Automation")) {
			//			Assert.assertTrue(true, "PASSED");
			System.out.println("Department Updated");
		}else {
			System.out.println("DEPARTMENT NOT UPDATED!!!");
			//			Assert.fail("FAILED");
		}
	}

	public void deleteEntry() throws InterruptedException  {
		System.out.println("Will delete entry for: "+ info.FNAME+ " "+info.LNAME);
		Thread.sleep(3000);
		clickElement("//div[contains(text(), '"+info.FNAME+"')]/../../div[@class='rt-tr -even']/div/div/span[@title='Delete']");
	}

	public void verifyDeletedEntry() {
		int ctr = driver.findElements(By.xpath("//div[contains(text(), '"+info.FNAME+"')]/../../div")).size();

		if(ctr>=1) {
			System.out.println("FAILED");
			//			Assert.fail("FAILED");
		}else {
			System.out.println("Entry " + info.FNAME + " is Deleted!");
			//			Assert.assertTrue(true, "PASSED");
		}
	}

	public void clickElement(String xpath) {
		driver.findElement(By.xpath(xpath)).click();
	}

	public void sendText(String xpath,  String keyToSend) {
		driver.findElement(By.xpath(xpath)).sendKeys(keyToSend);
	}

	public boolean isCookiePopUpDisplayed() {
		WebElement we = driver.findElement(By.xpath("//*[contains(text(), 'Accept All Cookies')]"));

		if(we.isDisplayed()) {
			we.click();
		}
		return false;
	}

}
