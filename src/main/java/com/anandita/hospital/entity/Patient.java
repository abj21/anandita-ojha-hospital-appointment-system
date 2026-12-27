package com.anandita.hospital.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
@Table(name="patients", uniqueConstraints=@UniqueConstraint(columnNames="email"))
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(min=2,max=80) private String fullName;
 @Email @NotBlank @Column(nullable=false,unique=true) private String email;
 @NotBlank @Pattern(regexp="^[0-9+()\\- ]{7,20}$",message="Phone number format is invalid") private String phone;
 public Patient() {}
 public Patient(String fullName,String email,String phone){this.fullName=fullName;this.email=email;this.phone=phone;}
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}