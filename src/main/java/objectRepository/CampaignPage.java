package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CampaignPage {
	
public CampaignPage(WebDriver driver)
	
	{

		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="campaignName")
	private WebElement campaignNameTF;
	
	@FindBy(name="campaignStatus")
	private WebElement campaignStatus;
	
	@FindBy(name="targetSize")
	private WebElement targetSizeTF;
	
	@FindBy(name="expectedCloseDate")
	private WebElement dateTF;
	
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement createCampaignSubmitBtn;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement toastMsg;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement closeMsg;
	
	@FindBy(xpath="//div[@class='dropdown-item logout']")
	private WebElement logoutBtn;

	public WebElement getCampaignNameTF() {
		return campaignNameTF;
	}
	
	public WebElement getCampaignStatus() {
		return campaignStatus;
	}

	public WebElement getTargetSizeTF() {
		return targetSizeTF;
	}

	public WebElement getDateTF() {
		return dateTF;
	}

	public WebElement getCreateCampaignSubmitBtn() {
		return createCampaignSubmitBtn;
	}

	public WebElement getToastMsg() {
		return toastMsg;
	}
	
	public WebElement getCloseMsg() {
		return closeMsg;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	
	
	
	
	
	

}
