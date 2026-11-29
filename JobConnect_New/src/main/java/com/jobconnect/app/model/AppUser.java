package com.jobconnect.app.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name="app_users", uniqueConstraints=@UniqueConstraint(name="uk_app_user_email",columnNames="email"))
public class AppUser implements UserDetails {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=90) private String fullName;
    @Column(nullable=false,length=180,unique=true) private String email;
    @Column(nullable=false) private String passwordHash;
    @Column(nullable=false,length=20) private String role="ROLE_SEEKER";
    protected AppUser() {}
    public AppUser(String fullName,String email,String passwordHash,String role){this.fullName=fullName.trim();this.email=email.trim().toLowerCase();this.passwordHash=passwordHash;this.role=role;}
    public Long getId(){return id;} public String getFullName(){return fullName;} public String getEmail(){return email;} public String getRole(){return role;}
    @Override public Collection<? extends GrantedAuthority> getAuthorities(){return List.of(new SimpleGrantedAuthority(role));}
    @Override public String getPassword(){return passwordHash;} @Override public String getUsername(){return email;}
    @Override public boolean isAccountNonExpired(){return true;} @Override public boolean isAccountNonLocked(){return true;} @Override public boolean isCredentialsNonExpired(){return true;} @Override public boolean isEnabled(){return true;}
}
