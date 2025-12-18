package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertiesFileUtility {

	public String toReadDataFromPropertiesFile(String Key) throws Throwable {
		 FileInputStream fis= new FileInputStream("./src/test/resources/Commondata.properties");
	      Properties Prop=new Properties();
	      Prop.load(fis);
	      String value = Prop.getProperty(Key);
	      return value;
	}

}
