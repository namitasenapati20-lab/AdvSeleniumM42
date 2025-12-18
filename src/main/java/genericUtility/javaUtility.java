package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class javaUtility {
	
	public int toGetRandomNo()
	{
		Random ran= new Random();
		int randomCount = ran.nextInt();
		return randomCount;
		
	}
	
	public char randomAlphabets()
	{
		char letter;
		Random rand= new Random();
		if(rand.nextBoolean())
		{
			letter=(char) ('a'+rand.nextInt(26));
		}
		else
		{
			letter=(char) ('A'+rand.nextInt(26));
		}
		return letter;
		
	}
	
	public String getCurrentDate()
	{
		Date date=new Date();
		SimpleDateFormat simd= new SimpleDateFormat("dd-MM-yyyy");
	       String currentDate = simd.format(date);
	        return currentDate;
	}
	
	public String toGetRequiredData(int days)
	{
		Date date=new Date();
		SimpleDateFormat simd= new SimpleDateFormat("dd-MM-yyyy");
	       simd.format(date);
	        Calendar cal = simd.getCalendar();
	        cal.add(Calendar.DAY_OF_MONTH,30);
	        String datereq = simd.format(cal.getTime());
	        return datereq;
	        
	}

}
