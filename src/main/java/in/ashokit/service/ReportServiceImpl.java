package in.ashokit.service;

import in.ashokit.binding.SearchRequest;
import in.ashokit.entity.CitizenEntity;
import in.ashokit.repository.CitizenRepository;
import in.ashokit.utils.ExcelGenerator;
import in.ashokit.utils.PdfGenerator;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    private final CitizenRepository repo;
    private final EmailService emailService;
    private final PdfGenerator pdfGenerator;
    private final ExcelGenerator excelGenerator;

    // Constructor Injection
    public ReportServiceImpl(
            CitizenRepository repo,
            EmailService emailService,
            PdfGenerator pdfGenerator,
            ExcelGenerator excelGenerator) {

        this.repo = repo;
        this.emailService = emailService;
        this.pdfGenerator = pdfGenerator;
        this.excelGenerator = excelGenerator;
    }

    @Override
    public List<String> getPlanNames() {
        return repo.getPlanNames();
    }

    @Override
    public List<String> getPlanStatuses() {
        return repo.getPlanStatuses();
    }

    @Override
    public List<CitizenEntity> search(SearchRequest request) {

        CitizenEntity entity = new CitizenEntity();

        if (request.getPlanName() != null
                && !request.getPlanName().isEmpty()) {
            entity.setPlanName(request.getPlanName());
        }

        if (request.getPlanStatus() != null
                && !request.getPlanStatus().isEmpty()) {
            entity.setPlanStatus(request.getPlanStatus());
        }

        if (request.getGender() != null
                && !request.getGender().isEmpty()) {
            entity.setGender(request.getGender());
        }

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreNullValues()
                .withIgnoreCase()
                .withStringMatcher(
                        ExampleMatcher.StringMatcher.EXACT
                );

        Example<CitizenEntity> example =
                Example.of(entity, matcher);

        return repo.findAll(example);
    }

    // Export PDF and send email
    @Override
    public boolean exportPdf(SearchRequest req, String email) {

        try {
            List<CitizenEntity> citizens = search(req);

            if (citizens.isEmpty()) {
                return false;
            }
            byte[] pdf = pdfGenerator.generatePdf(citizens);
            emailService.sendAttachment(
                    email,
                    "Citizen Report PDF",
                    "Please find the citizen report attached.",
                    pdf,
                    "CitizenReport.pdf"
            );
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Export Excel and send email
    @Override
    public boolean exportExcel(SearchRequest req, String email) {
        try {
            List<CitizenEntity> citizens = search(req);

            if (citizens.isEmpty()) {
                return false;
            }
            byte[] excel = excelGenerator.generateExcel(citizens);
            emailService.sendAttachment(
                    email,
                    "Citizen Report Excel",
                    "Please find the citizen report attached.",
                    excel,
                    "CitizenReport.xlsx"
            );
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    // Download Functionality
    @Override
    public byte[] downloadPdf(SearchRequest req) {

        List<CitizenEntity> citizens = search(req);

        return pdfGenerator.generatePdf(citizens);
    }

    @Override
    public byte[] downloadExcel(SearchRequest req) {

        List<CitizenEntity> citizens = search(req);

        return excelGenerator.generateExcel(citizens);
    }
}