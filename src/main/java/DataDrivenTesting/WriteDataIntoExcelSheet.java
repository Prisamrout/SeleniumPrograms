package DataDrivenTesting;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteDataIntoExcelSheet {
    public static void main(String[] args) throws InterruptedException, IOException {

        // driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        FileInputStream fis = new FileInputStream("TestData/Dataa.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("sheet1");
        Row rw = sh.getRow(1);
        Cell cel = rw.createCell(5);
        cel.setCellValue("HIIIIII");
        FileOutputStream fos=new FileOutputStream("TestData/Dataa.xlsx");
        wb.write(fos);
        fos.close();
    }
}
