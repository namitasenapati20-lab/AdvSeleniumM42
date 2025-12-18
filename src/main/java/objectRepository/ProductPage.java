package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	
public ProductPage(WebDriver driver)
	
	{

		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement addProductBtn;
	
	@FindBy(name="productName")
	private WebElement productName;
	
	@FindBy(name="productCategory")
	private WebElement productCategory;
	
	@FindBy(name="quantity")
	private WebElement pQuantity;
	
	@FindBy(name="price")
	private WebElement PPrice;
	
	@FindBy(name="vendorId")
	private WebElement vendorId;
	
	@FindBy(xpath="//button[text()='Add']")
	private WebElement addProduct;
	

	public WebElement getProduct() {
		return addProductBtn;
	}

	public WebElement getProductName() {
		return productName;
	}

	public WebElement getProductCategory() {
		return productCategory;
	}

	public WebElement getpQuantity() {
		return pQuantity;
	}

	public WebElement getPPrice() {
		return PPrice;
	}

	public WebElement getVendorId() {
		return vendorId;
	}

	public WebElement getAddProduct() {
		return addProduct;
	}

	  
    
	
	
	

}
