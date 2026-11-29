package com.jobconnect.app.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name="jobs")
public class Job {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max=140) @Column(nullable=false,length=140) private String title;
    @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String company;
    @NotBlank @Size(max=120) @Column(nullable=false,length=120) private String location;
    @NotBlank @Size(max=40) @Column(nullable=false,length=40) private String jobType;
    @NotBlank @Size(max=60) @Column(nullable=false,length=60) private String salary;
    @NotBlank @Size(max=4000) @Column(nullable=false,length=4000) private String description;
    @Column(nullable=false) private LocalDate postedDate=LocalDate.now();
    public Job() {}
    public Job(String title,String company,String location,String jobType,String salary,String description){this.title=title;this.company=company;this.location=location;this.jobType=jobType;this.salary=salary;this.description=description;this.postedDate=LocalDate.now();}
    @PrePersist void setPostedDate(){if(postedDate==null)postedDate=LocalDate.now();}
    public Long getId(){return id;} public String getTitle(){return title;} public String getCompany(){return company;} public String getLocation(){return location;} public String getJobType(){return jobType;} public String getSalary(){return salary;} public String getDescription(){return description;} public LocalDate getPostedDate(){return postedDate;}
    public void setId(Long id){this.id=id;} public void setTitle(String v){title=v;} public void setCompany(String v){company=v;} public void setLocation(String v){location=v;} public void setJobType(String v){jobType=v;} public void setSalary(String v){salary=v;} public void setDescription(String v){description=v;}
}
