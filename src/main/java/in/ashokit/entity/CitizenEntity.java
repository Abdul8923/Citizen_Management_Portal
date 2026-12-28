package in.ashokit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "CITIZENS_REPORTS")
public class CitizenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer citizenId;
    private String citizenName;
    private String planName;
    private String planStatus;
    private String gender;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double benefitAmount;
    private String denialReason;
    @Column(name = "TERMINATED_DATE")
    private LocalDate terminateDate;
    @Column(name = "TERMINATED_REASON")
    private String terminationReason;


}
