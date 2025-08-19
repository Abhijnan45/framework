package utilityfiles;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class ExcelUtils {
	private Workbook workbook;
	private Sheet sheet;

	public ExcelUtils(String excelPath, String sheetName) throws IOException {
		FileInputStream fis = new FileInputStream(excelPath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
	}

	public int getRowCount() {
		return sheet.getPhysicalNumberOfRows();
	}

	public int getColumnCount() {
		return sheet.getRow(0).getPhysicalNumberOfCells();
	}

	public String getCellData(int rowNum, int colNum) {
		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
	}

	public String getCellDataByHeader(int rowNum, String headerName) {
		Row headerRow = sheet.getRow(0);
		for (int i = 0; i < headerRow.getPhysicalNumberOfCells(); i++) {
			if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase(headerName)) {
				return getCellData(rowNum, i);
			}
		}
		return null;
	}

	public void setCellData(int rowNum, int colNum, String value) {
		Row row = sheet.getRow(rowNum);
		if (row == null)
			row = sheet.createRow(rowNum);
		Cell cell = row.getCell(colNum);
		if (cell == null)
			cell = row.createCell(colNum);
		cell.setCellValue(value);
	}

	public void saveAndClose(String filePath) throws IOException {
		FileOutputStream fos = new FileOutputStream(filePath);
		workbook.write(fos);
		workbook.close();
		fos.close();
	}

	public List<Map<String, String>> getDataAsMap() {
		List<Map<String, String>> testDataAllRows = new ArrayList<>();
		Row headerRow = sheet.getRow(0);
		int rowCount = getRowCount();
		int colCount = getColumnCount();

		for (int i = 1; i < rowCount; i++) {
			Map<String, String> rowData = new LinkedHashMap<>();
			Row currentRow = sheet.getRow(i);
			for (int j = 0; j < colCount; j++) {
				String key = headerRow.getCell(j).getStringCellValue();
				String value = getCellData(i, j);
				rowData.put(key, value);
			}
			testDataAllRows.add(rowData);
		}

		return testDataAllRows;
	}

	public List<String> getSheetNames() {
		List<String> sheetNames = new ArrayList<>();
		for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
			sheetNames.add(workbook.getSheetName(i));
		}
		return sheetNames;
	}

	public List<String> getRowData(int rowNum) {
		List<String> rowData = new ArrayList<>();
		Row row = sheet.getRow(rowNum);
		if (row != null) {
			for (Cell cell : row) {
				rowData.add(new DataFormatter().formatCellValue(cell));
			}
		}
		return rowData;
	}

	public List<String> getColumnData(int colNum) {
		List<String> columnData = new ArrayList<>();
		int rowCount = getRowCount();
		for (int i = 1; i < rowCount; i++) {
			columnData.add(getCellData(i, colNum));
		}
		return columnData;
	}

	public int getLastRowNumber() {
		return sheet.getLastRowNum();
	}

}
