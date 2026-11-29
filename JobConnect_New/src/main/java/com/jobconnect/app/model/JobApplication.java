package com.jobconnect.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="job_applications",uniqueConstraints=@UniqueConstraint(name="uk_application_job_user",columnNames={"job_id","applicant_id"}))
public class JobApplication {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="job_id",nullable=false) private Job job;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="applicant_id",nullable=false) private AppUser applicant;
    @Column(length=2000) private String coverLetter;
    @Column(nullable=false) private LocalDateTime appliedAt=LocalDateTime.now();
    protected JobApplication() {}
    public JobApplication(Job job,AppUser applicant,String coverLetter){this.job=job;this.applicant=applicant;this.coverLetter=coverLetter;}
    public Long getId(){return id;} public Job getJob(){return job;} public AppUser getApplicant(){return applicant;} public String getCoverLetter(){return coverLetter;} public LocalDateTime getAppliedAt(){return appliedAt;}
}
