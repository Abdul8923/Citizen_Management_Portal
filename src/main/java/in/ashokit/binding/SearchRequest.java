package in.ashokit.binding;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class SearchRequest {

    private String planName;
    private String planStatus;
    private String gender;
    private LocalDate startDate;
    private LocalDate endDate;
}