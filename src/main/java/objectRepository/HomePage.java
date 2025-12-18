package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	
	public HomePage(WebDriver driver)
	
	{

		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText="Campaigns")
	private WebElement campaigns;
	
	@FindBy(linkText="Products")
	private WebElement Product;
	
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement CreateCampBtn;
	
	
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement UserIcon;
	
    @FindBy(xpath="//div[@class='dropdown-item logout']")
    private WebElement Logout;
    
    

	public WebElement getCampaigns() {
		return campaigns;
	}

	public WebElement getProduct() {
		return Product;
	}

	public WebElement getCreateCampBtn() {
		return CreateCampBtn;
	}

	public WebElement getUserIcon() {
		return UserIcon;
	}

	public WebElement getLogout() {
		return Logout;
	}
    
    
}
