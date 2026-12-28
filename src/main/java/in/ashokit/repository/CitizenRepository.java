package in.ashokit.repository;

import in.ashokit.entity.CitizenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitizenRepository extends JpaRepository<CitizenEntity,Integer> {
    // HQl query to get specific
    // dropdown data from table
    @Query("Select distinct(planName) from CitizenEntity")
    List<String> getPlanNames();

    @Query("Select distinct(planStatus) from CitizenEntity")
    List<String> getPlanStatuses();
}
