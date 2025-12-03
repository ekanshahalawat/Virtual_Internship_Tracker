package Internship_Tracker;

import java.io.*;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class BinaryToExcelExporter {

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        // Use the same file path as TrackerData
        String binaryFileName = "D:\\oots_data\\trackerData.dat";   // Your binary data file
        String excelFileName = "D:\\oots_data\\InternData.xlsx";    // Excel output file

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(binaryFileName))) {
            List<Intern> interns = (List<Intern>) ois.readObject();

            // Create Excel workbook and sheet
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Intern Data");

            // Create header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Name");
            header.createCell(1).setCellValue("Intern ID");
            header.createCell(2).setCellValue("Email");
            header.createCell(3).setCellValue("Assigned Tasks");
            header.createCell(4).setCellValue("Completed Tasks");
            header.createCell(5).setCellValue("Progress (%)");

            // Fill data rows
            int rowNum = 1;
            for (Intern intern : interns) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(intern.getName());
                row.createCell(1).setCellValue(intern.getInternId());
                row.createCell(2).setCellValue(intern.getEmail());

                // Collect task info
                StringBuilder taskNames = new StringBuilder();
                int completedCount = 0;

                if (intern.getTasks() != null) {
                    for (Task t : intern.getTasks()) {
                        if ("Completed".equalsIgnoreCase(t.getStatus())) {
                            completedCount++;
                            taskNames.append(t.getTitle()).append(" (Done), ");
                        } else {
                            taskNames.append(t.getTitle()).append(", ");
                        }
                    }
                }

                String taskList = taskNames.length() > 0
                        ? taskNames.substring(0, taskNames.length() - 2)
                        : "No Tasks";

                row.createCell(3).setCellValue(taskList);
                row.createCell(4).setCellValue(completedCount);
                row.createCell(5).setCellValue(intern.getProgress());
            }

            // Auto-size columns for neat layout
            for (int i = 0; i < 6; i++) {
                sheet.autoSizeColumn(i);
            }

            // Save Excel file
            try (FileOutputStream fos = new FileOutputStream(excelFileName)) {
                workbook.write(fos);
            }
            workbook.close();

            System.out.println("✅ Excel file successfully created at: " + excelFileName);

        } catch (FileNotFoundException e) {
            System.err.println("⚠️ Binary file not found: " + binaryFileName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
