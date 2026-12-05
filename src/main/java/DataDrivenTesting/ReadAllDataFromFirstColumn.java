package DataDrivenTesting;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ReadAllDataFromFirstColumn {
    public static void main(String[] args) throws InterruptedException, IOException {

        // driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        FileInputStream fis = new FileInputStream("TestData/Dataa.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh=wb.getSheet("sheet1");
        int rw=sh.getLastRowNum();
        for(int i=0;i<=rw-1;i++)
        {
            Row rw1=sh.getRow(i);
            String coldata=rw1.getCell(0).getStringCellValue();
            System.out.println(coldata);
        }
    }
}