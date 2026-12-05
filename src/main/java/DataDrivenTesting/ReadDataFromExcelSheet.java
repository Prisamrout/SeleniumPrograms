package DataDrivenTesting;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadDataFromExcelSheet {
    public static void main(String[] args) throws InterruptedException, IOException {

        // driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        FileInputStream fis = new FileInputStream("TestData/Dataa.xlsx");
//       Workbook wb=WorkbookFactory.create(fis);
//       Sheet sh=wb.getSheet("Sheet1");
//       Row rw=sh.getRow(0);
//       Cell cel=rw.getCell(1);
//       String data=cel.getStringCellValue();
        //System.out.println(data);
        String data=WorkbookFactory.create(fis).getSheet("Sheet1").getRow(0).getCell(1).getStringCellValue();
        System.out.println(data);
    }

}

