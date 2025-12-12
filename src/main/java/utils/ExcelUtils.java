package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils {
    public static List<String[]> readExcel(String path) {
        List<String[]> data = new ArrayList<>();
        try(FileInputStream fis = new FileInputStream(path);
            XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();
            while(rows.hasNext()) {
                Row row = rows.next();
                int colCount = row.getLastCellNum();
                String[] cols = new String[colCount];
                for(int i=0;i<colCount;i++){
                    if(row.getCell(i) != null)
                       cols[i] = row.getCell(i).toString();
                    else
                       cols[i] = "";
                }
                data.add(cols);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}
