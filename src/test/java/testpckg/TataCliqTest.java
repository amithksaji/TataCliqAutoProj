package testpckg;

import java.io.IOException;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import basepckg.TataCliqBase;
import pagepckg.TataCliqPage;
import utilities.TataCliqExcelutils;

public class TataCliqTest extends TataCliqBase{
	@Test
	public void Shop() throws IOException {
		TataCliqPage ob=new TataCliqPage(driver);
		ob.signing();
		ob.login();
		ob.useEmail();
		
		String xl="E:\\Software Testing\\Trial\\Book1.xlsx";
		String sheet="sheet1";
		int rowCount=TataCliqExcelutils.getRowCount(xl, sheet);
		for(int i=1;i<rowCount;i++) {
			String userName=TataCliqExcelutils.getCellValue(xl, sheet, i, 0);
			System.out.println("Username: "+userName);
		ob.emailEnter(userName);
		}
//		ob.categories();
		ob.gadgets();
		test.log(Status.PASS,"View gadgets");
		ob.dropdown();
		ob.chooseitem();
		ob.addCart();
		test.log(Status.INFO,"Item successfully added to cart");
		ob.cartView();
		ob.screenshotCapture();
	}

}
