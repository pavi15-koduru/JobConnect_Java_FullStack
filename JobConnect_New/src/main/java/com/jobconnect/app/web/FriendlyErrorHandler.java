package com.jobconnect.app.web;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class FriendlyErrorHandler {
 @ExceptionHandler(EntityNotFoundException.class) public String notFound(EntityNotFoundException ex,Model model){model.addAttribute("title","Page not found");model.addAttribute("message",ex.getMessage());return "error";}
 @ExceptionHandler(Exception.class) public String generalError(Exception ex,Model model){model.addAttribute("title","Something went wrong");model.addAttribute("message","Please try again. If the problem continues, return to the home page.");return "error";}
}
