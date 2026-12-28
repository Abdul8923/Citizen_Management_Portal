
package in.ashokit.utils;

import in.ashokit.entity.CitizenEntity;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.util.List;
@Component
public class PdfGenerator {

    public byte[] generatePdf(List<CitizenEntity> citizens) {

        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();

        try {
            Document document = new Document();

            PdfWriter.getInstance(document, outputStream);

            document.open();

            document.add(new Paragraph("Citizen Management Report"));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(5);

            table.addCell("ID");
            table.addCell("Name");
            table.addCell("Plan Name");
            table.addCell("Plan Status");
            table.addCell("Benefit Amount");

            for (CitizenEntity citizen : citizens) {

                table.addCell(String.valueOf(citizen.getCitizenId()));
                table.addCell(citizen.getCitizenName());
                table.addCell(citizen.getPlanName());
                table.addCell(citizen.getPlanStatus());
                table.addCell(String.valueOf(citizen.getBenefitAmount()));
            }

            document.add(table);
            document.close();

        } catch (Exception e) {
            throw new RuntimeException("PDF generation failed", e);
        }

        return outputStream.toByteArray();
    }
}
