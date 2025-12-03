package Internship_Tracker;

import java.io.*;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class TrackerData implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Intern> internList = new ArrayList<>();

    // File paths
    private static final String DATA_FILE = "D:\\oots_data\\trackerData.dat";
    private static final String EXCEL_FILE = "D:\\oots_data\\InternData.xlsx";

    // Load data from binary file
    @SuppressWarnings("unchecked")
    public void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            internList = (List<Intern>) ois.readObject();
            System.out.println("✅ Data loaded successfully from binary file.");
        } catch (FileNotFoundException e) {
            System.out.println("ℹ️ No previous data found, starting fresh.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Save data to binary file AND export to Excel
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(internList);
            System.out.println("💾 Data saved successfully to binary file.");

            // After saving, also export to Excel
            exportToExcel();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Export intern data to Excel automatically
    private void exportToExcel() {
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = workbook.createSheet("Intern Data");

            // Create header
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Name");
            header.createCell(1).setCellValue("Intern ID");
            header.createCell(2).setCellValue("Email");
            header.createCell(3).setCellValue("Assigned Tasks");
            header.createCell(4).setCellValue("Completed Tasks");
            header.createCell(5).setCellValue("Progress (%)");

            // Fill rows
            int rowNum = 1;
            for (Intern intern : internList) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(intern.getName());
                row.createCell(1).setCellValue(intern.getInternId());
                row.createCell(2).setCellValue(intern.getEmail());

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

            // Auto-size columns
            for (int i = 0; i < 6; i++) {
                sheet.autoSizeColumn(i);
            }

            // Save Excel file
            try (FileOutputStream fos = new FileOutputStream(EXCEL_FILE)) {
                workbook.write(fos);
            }

            System.out.println("📘 Excel file successfully exported to: " + EXCEL_FILE);

        } catch (Exception e) {
            System.err.println("⚠️ Error exporting Excel file: " + e.getMessage());
        }
    }

    public List<Intern> getInternList() {
        return internList;
    }

    public void addIntern(Intern intern) {
        internList.add(intern);
    }
}
