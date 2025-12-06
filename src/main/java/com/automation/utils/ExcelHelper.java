package com.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelHelper {
    public static List<Map<String, String>> readExcel(String filePath) {
        List<Map<String, String>> data = new ArrayList<>();
        
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);
            
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                
                Map<String, String> rowData = new HashMap<>();
                // Read first two columns
                rowData.put("username", getCellValue(row.getCell(0)));
                rowData.put("password", getCellValue(row.getCell(1)));
                data.add(rowData);
            }
        } catch (Exception e) {
            System.err.println("Error reading Excel: " + e.getMessage());
        }
        return data;
    }
    
    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        return cell.getStringCellValue();
    }
}