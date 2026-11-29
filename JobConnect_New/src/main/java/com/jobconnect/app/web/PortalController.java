package com.jobconnect.app.web;

import com.jobconnect.app.model.AppUser;
import com.jobconnect.app.model.Job;
import com.jobconnect.app.service.PortalService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PortalController {
 private final PortalService portal;
 public PortalController(PortalService portal){this.portal=portal;}
 @GetMapping("/") String home(@RequestParam(required=false) String keyword,@RequestParam(required=false) String location,Model model){model.addAttribute("jobs",portal.searchJobs(keyword,location));model.addAttribute("keyword",keyword);model.addAttribute("location",location);return "index";}
 @GetMapping("/jobs/{id}") String jobDetail(@PathVariable long id,@AuthenticationPrincipal AppUser user,Model model){model.addAttribute("job",portal.getJob(id));model.addAttribute("signedIn",user!=null);model.addAttribute("hasApplied",user!=null&&portal.hasApplied(id,user.getId()));return "job-detail";}
 @GetMapping("/register") String register(Model model){model.addAttribute("form",new RegistrationForm());return "register";}
 @PostMapping("/register") String registerPost(@Valid @ModelAttribute("form") RegistrationForm form,BindingResult errors,RedirectAttributes flash){if(errors.hasErrors())return "register";try{portal.register(form.fullName,form.email,form.password);}catch(IllegalArgumentException ex){errors.rejectValue("email","duplicate",ex.getMessage());return "register";}flash.addFlashAttribute("success","Your account is ready. Sign in to continue.");return "redirect:/login";}
 @GetMapping("/login") String login(@RequestParam(required=false) String error,Model model){if(error!=null)model.addAttribute("loginError",true);return "login";}
 @PostMapping("/jobs/{id}/apply") String apply(@PathVariable long id,@RequestParam(defaultValue="") @Size(max=2000) String coverLetter,@AuthenticationPrincipal AppUser user,RedirectAttributes flash){if(coverLetter.length()>2000){flash.addFlashAttribute("error","Cover letters must be 2,000 characters or fewer.");return "redirect:/jobs/"+id;}try{portal.apply(id,user,coverLetter);flash.addFlashAttribute("success","Your application was submitted successfully.");}catch(IllegalArgumentException ex){flash.addFlashAttribute("error",ex.getMessage());}return "redirect:/jobs/"+id;}
 @GetMapping("/dashboard") String dashboard(@AuthenticationPrincipal AppUser user,Model model){model.addAttribute("applications",portal.getApplications(user.getId()));return "dashboard";}
 @GetMapping("/admin") String admin(Model model){model.addAttribute("jobs",portal.allJobs());return "admin";}
 @GetMapping("/admin/jobs/new") String newJob(Model model){model.addAttribute("job",new Job());model.addAttribute("formTitle","Add a job");return "job-form";}
 @GetMapping("/admin/jobs/{id}/edit") String editJob(@PathVariable long id,Model model){model.addAttribute("job",portal.getJob(id));model.addAttribute("formTitle","Edit job");return "job-form";}
 @PostMapping("/admin/jobs") String saveJob(@Valid @ModelAttribute("job") Job job,BindingResult errors,Model model){if(errors.hasErrors()){model.addAttribute("formTitle",job.getId()==null?"Add a job":"Edit job");return "job-form";}portal.saveJob(job);return "redirect:/admin";}
 @PostMapping("/admin/jobs/{id}/delete") String deleteJob(@PathVariable long id,RedirectAttributes flash){portal.deleteJob(id);flash.addFlashAttribute("success","The job listing was deleted.");return "redirect:/admin";}
 public static class RegistrationForm {
  @NotBlank @Size(max=90) private String fullName;
  @NotBlank @Email @Size(max=180) private String email;
  @NotBlank @Size(min=8,max=72) private String password;
  public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
  public String getEmail(){return email;} public void setEmail(String v){email=v;}
  public String getPassword(){return password;} public void setPassword(String v){password=v;}
 }
}
