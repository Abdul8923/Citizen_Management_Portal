package in.ashokit.service;

import in.ashokit.binding.SearchRequest;
import in.ashokit.entity.CitizenEntity;

import java.util.List;

public interface ReportService {
    List<String> getPlanNames();
    List<String> getPlanStatuses();
    List<CitizenEntity> search(SearchRequest request);
    boolean exportPdf(SearchRequest req, String email);
    boolean exportExcel(SearchRequest req, String email);
    // Download
    byte[] downloadPdf(SearchRequest req);
    byte[] downloadExcel(SearchRequest req);

}