package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelUtil {
    public static void writeHotelsToExcel(List<String> hotels, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
			Sheet sheet = workbook.createSheet("Top Hotels");

			int rowCount = 0;
			for (String hotel : hotels) {
			    Row row = sheet.createRow(rowCount++);
			    Cell cell = row.createCell(0);
			    cell.setCellValue(hotel);
			}

			try {
			    File file = new File(filePath);
			    File parentDir = file.getParentFile();
			    if (parentDir != null && !parentDir.exists()) {
			        parentDir.mkdirs(); // ✅ create folder if missing
			    }

			    try (FileOutputStream outputStream = new FileOutputStream(file)) {
			        workbook.write(outputStream);
			        System.out.println(" Excel file written: " + file.getAbsolutePath());
			    }
			} catch (IOException e) {
			    e.printStackTrace();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}
