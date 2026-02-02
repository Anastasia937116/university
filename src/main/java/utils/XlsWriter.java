package utils;

import model.Statistics;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class XlsWriter {

    public static void writeStatisticsToXls(List<Statistics> stats, String filePath) {

        try (Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet("Statistics");

            // ---------- Создание стиля заголовка ----------
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);

            // ---------- Заголовок ----------
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Профиль", "Средний балл", "Количество студентов",
                    "Количество университетов", "Названия университетов"};

            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // ---------- Данные ----------
            int rowNum = 1;
            for (Statistics stat : stats) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(stat.getProfile().getProfileName());
                row.createCell(1).setCellValue(stat.getAvgScore());
                row.createCell(2).setCellValue(stat.getStudentCount());
                row.createCell(3).setCellValue(stat.getUniversityCount());
                row.createCell(4).setCellValue(String.join(", ", stat.getUniversityNames()));
            }

            // ---------- Сохранение файла ----------
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}