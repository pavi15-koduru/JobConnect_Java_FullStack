package com.jobconnect.app.config;

import com.jobconnect.app.model.AppUser;
import com.jobconnect.app.model.Job;
import com.jobconnect.app.repository.JobRepository;
import com.jobconnect.app.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DemoData {
 @Bean CommandLineRunner seed(JobRepository jobs,UserRepository users,PasswordEncoder encoder){return args->{
  if(jobs.count()==0){
   jobs.save(new Job("Java Backend Developer","Northstar Labs","Bengaluru, India","Full-time","₹8–12 LPA","Build reliable Spring Boot services, contribute to thoughtful API design, and work with a supportive engineering team.\n\nWhat you will do\n• Develop and maintain Java services\n• Collaborate with product and QA\n• Improve application performance and reliability"));
   jobs.save(new Job("Frontend Engineer","BrightPath","Remote, India","Full-time","₹6–10 LPA","Create accessible, responsive interfaces for products used by growing teams.\n\nWhat you will do\n• Build polished web experiences\n• Work with HTML, CSS, JavaScript and APIs\n• Partner closely with design and engineering"));
   jobs.save(new Job("Software Engineering Intern","Orbit Systems","Hyderabad, India","Internship","₹25,000 / month","Learn from an experienced team while contributing to real software.\n\nWhat you will do\n• Help build Java applications\n• Write and review tests\n• Learn modern development workflows"));
   jobs.save(new Job("Product Support Specialist","CommonGround","Pune, India","Full-time","₹5–7 LPA","Help customers succeed with clear communication and practical technical support.\n\nWhat you will do\n• Troubleshoot product questions\n• Share customer feedback with product teams\n• Build helpful support resources"));
  }
  String email=System.getenv("JOBCONNECT_ADMIN_EMAIL"),password=System.getenv("JOBCONNECT_ADMIN_PASSWORD");
  if(email!=null&&!email.isBlank()&&password!=null&&password.length()>=12&&!users.existsByEmailIgnoreCase(email))users.save(new AppUser("JobConnect Admin",email,encoder.encode(password),"ROLE_ADMIN"));
 };}
}
