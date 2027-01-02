
package in.ashokit.utils;

import in.ashokit.entity.CitizenEntity;
import in.ashokit.service.EmailService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.util.List;
@Component
public class ExcelGenerator {
    @Autowired
    private EmailService emailService;
    public byte[] generateExcel(List<CitizenEntity> citizens) {

        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream outputStream =
                     new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Citizens");

            Row header = sheet.createRow(0);

            String[] columns = {
                    "ID", "Name", "Plan Name",
                    "Plan Status", "Gender", "Start Date",
                    "End Date", "Benefit Amount"
            };

            for (int i = 0; i < columns.length; i++) {
                header.createCell(i).setCellValue(columns[i]);
            }

            int rowNum = 1;

            for (CitizenEntity citizen : citizens) {

                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(citizen.getCitizenId());
                row.createCell(1).setCellValue(citizen.getCitizenName());
                row.createCell(2).setCellValue(citizen.getPlanName());
                row.createCell(3).setCellValue(citizen.getPlanStatus());
                row.createCell(4).setCellValue(citizen.getGender());

                row.createCell(5).setCellValue(
                        String.valueOf(citizen.getStartDate()));

                row.createCell(6).setCellValue(
                        String.valueOf(citizen.getEndDate()));

                row.createCell(7).setCellValue(
                        citizen.getBenefitAmount() != null
                                ? citizen.getBenefitAmount() : 0.0);
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(outputStream);

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Excel generation failed", e);
        }
    }
    // Generate And send Excel
    public void generateAndSendExcel(List<CitizenEntity> citizens, String email)
            throws Exception {

        byte[] excel = generateExcel(citizens);

        emailService.sendAttachment(
                email,
                "Citizen Report Excel",
                "Please find the citizen report attached.",
                excel,
                "CitizenReport.xlsx"
        );
    }
}
