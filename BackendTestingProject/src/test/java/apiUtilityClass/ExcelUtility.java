package apiUtilityClass;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
    
    
    /**
     * this method is used to read multiple data from excel
     * @throws IOException
      * @param row length
     * @param column length
     * @param sheetName
     */
    public Object[][] readingMultipleDataFromExcel(int rows,int columns,String sheetName) throws IOException
    {
        Object[][] data= new Object[rows][columns];
        FileInputStream fis= new FileInputStream("C:\\Users\\User\\eclipse-workspace\\BackendTestingProject\\testdata\\testdata.xlsx");
        Workbook w = WorkbookFactory.create(fis);
        Sheet sh = w.getSheet(sheetName);
        
        for(int i=0;i<rows;i++)
        {
            for(int j=0;j<columns;j++)
            {
                data[i][j]=sh.getRow(i).getCell(j).toString();
            }

        }
        return data;
    }
    /**
     * this method is used to get last row  from excel
     * @throws IOException
     * 
     */
    public int getLastRow(String sheetName) throws IOException
    {
        FileInputStream fis= new FileInputStream("C:\\Users\\User\\eclipse-workspace\\BackendTestingProject\\testdata\\testdata.xlsx");
        Workbook w = WorkbookFactory.create(fis);
        Sheet sh = w.getSheet(sheetName);
        return sh.getLastRowNum();
        
        
        
    }

}