package com.jobconnect.app;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

class PasswordHashingTest {
 @Test void passwordsAreHashedAndCanBeVerified(){
  var encoder=new BCryptPasswordEncoder();String password="sample-demo-password";String hash=encoder.encode(password);
  assertNotEquals(password,hash);assertTrue(encoder.matches(password,hash));assertFalse(encoder.matches("wrong-password",hash));
 }
}
