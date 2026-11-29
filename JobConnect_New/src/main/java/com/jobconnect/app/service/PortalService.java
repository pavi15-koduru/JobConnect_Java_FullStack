package com.jobconnect.app.service;

import com.jobconnect.app.model.AppUser;
import com.jobconnect.app.model.Job;
import com.jobconnect.app.model.JobApplication;
import com.jobconnect.app.repository.ApplicationRepository;
import com.jobconnect.app.repository.JobRepository;
import com.jobconnect.app.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PortalService {
 private final JobRepository jobs;private final UserRepository users;private final ApplicationRepository applications;private final PasswordEncoder encoder;
 public PortalService(JobRepository jobs,UserRepository users,ApplicationRepository applications,PasswordEncoder encoder){this.jobs=jobs;this.users=users;this.applications=applications;this.encoder=encoder;}
 public List<Job> searchJobs(String keyword,String location){return jobs.search(clean(keyword),clean(location));}
 public Job getJob(long id){return jobs.findById(id).orElseThrow(()->new EntityNotFoundException("That job listing could not be found."));}
 @Transactional public void register(String name,String email,String password){if(users.existsByEmailIgnoreCase(email.trim()))throw new IllegalArgumentException("An account already exists for that email address.");users.save(new AppUser(name,email,encoder.encode(password),"ROLE_SEEKER"));}
 @Transactional public void apply(long jobId,AppUser applicant,String coverLetter){Job job=getJob(jobId);if(applications.existsByJobIdAndApplicantId(jobId,applicant.getId()))throw new IllegalArgumentException("You have already applied for this position.");applications.save(new JobApplication(job,applicant,coverLetter==null?"":coverLetter.trim()));}
 public List<JobApplication> getApplications(long userId){return applications.findDashboardApplications(userId);}
 public boolean hasApplied(long jobId,long userId){return applications.existsByJobIdAndApplicantId(jobId,userId);}
 public List<Job> allJobs(){return jobs.findAll();}
 @Transactional public Job saveJob(Job job){return jobs.save(job);}
 @Transactional public void deleteJob(long jobId){applications.deleteAllForJob(jobId);jobs.deleteById(jobId);}
 private static String clean(String s){return s==null||s.isBlank()?null:s.trim();}
}
