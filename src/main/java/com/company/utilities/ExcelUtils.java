package com.company.utilities;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    private static final String EXCEL_FILE_PATH =
            "/testdata/RegisterData_AllCellTypes.xlsx";

    public static Object[][] getSheetData(String sheetName) {

        // Step 1: Read Excel file
        try (InputStream input = ExcelUtils.class
                .getResourceAsStream(EXCEL_FILE_PATH)) {

            // Step 2: Check whether file exists
            if (input == null) {
                throw new RuntimeException(
                        "Excel file not found: " + EXCEL_FILE_PATH);
            }

            // Step 3: Open workbook
            try (Workbook workbook = WorkbookFactory.create(input)) {

                // Step 4: Get required sheet
                Sheet sheet = workbook.getSheet(sheetName);

                if (sheet == null) {
                    throw new RuntimeException(
                            "Sheet not found: " + sheetName);
                }

                // Step 5: Check whether sheet is empty
                Row headerRow = sheet.getRow(0);

                if (headerRow == null || headerRow.getLastCellNum() <= 0) {
                    throw new RuntimeException(
                            "Excel sheet is empty: " + sheetName);
                }

                int totalRows = sheet.getLastRowNum();
                int totalColumns = headerRow.getLastCellNum();

                if (totalRows == 0) {
                    throw new RuntimeException(
                            "No test data available in sheet: " + sheetName);
                }

                // Step 6: Prepare output array
                Object[][] data = new Object[totalRows][totalColumns];

                // Step 7: Prepare formatter and formula evaluator
                DataFormatter formatter = new DataFormatter();

                FormulaEvaluator evaluator = workbook
                        .getCreationHelper()
                        .createFormulaEvaluator();

                // Step 8: Read all data rows
                for (int i = 1; i <= totalRows; i++) {

                    Row row = sheet.getRow(i);

                    for (int j = 0; j < totalColumns; j++) {

                        // Handle missing rows
                        if (row == null) {
                            data[i - 1][j] = "";
                            continue;
                        }

                        // Handle missing or blank cells
                        Cell cell = row.getCell(
                                j,
                                Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);

                        if (cell == null) {
                            data[i - 1][j] = "";
                        } else {

                            // Read different Excel cell types
                            data[i - 1][j] = formatter.formatCellValue(
                                    cell, evaluator);
                        }
                    }
                }

                return data;
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to read Excel data from sheet: " + sheetName,
                    e);
        }
    }
}