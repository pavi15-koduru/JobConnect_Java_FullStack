package com.jobconnect.app.repository;
import com.jobconnect.app.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ApplicationRepository extends JpaRepository<JobApplication,Long>{
 boolean existsByJobIdAndApplicantId(Long jobId,Long applicantId);
 @Query("select a from JobApplication a join fetch a.job where a.applicant.id=:userId order by a.appliedAt desc") List<JobApplication> findDashboardApplications(@Param("userId") Long userId);
 @Modifying @Query("delete from JobApplication a where a.job.id=:jobId") void deleteAllForJob(@Param("jobId") Long jobId);
}
