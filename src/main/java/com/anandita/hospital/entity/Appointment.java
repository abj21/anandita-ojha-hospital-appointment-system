package com.anandita.hospital.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name="appointments",indexes=@Index(name="idx_doctor_date_time",columnList="doctor_id,appointmentDate,appointmentTime"))
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
 @ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
 @NotNull @FutureOrPresent private LocalDate appointmentDate;
 @NotNull private LocalTime appointmentTime;
 @Column(length=500) private String reason;
 @Enumerated(EnumType.STRING) private AppointmentStatus status=AppointmentStatus.BOOKED;
 public Appointment() {}
 public Appointment(Patient p,Doctor d,LocalDate date,LocalTime time,String reason){patient=p;doctor=d;appointmentDate=date;appointmentTime=time;this.reason=reason;status=AppointmentStatus.BOOKED;}
 public Long getId(){return id;} public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
 public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
 public LocalDate getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(LocalDate v){appointmentDate=v;}
 public LocalTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalTime v){appointmentTime=v;}
 public String getReason(){return reason;} public void setReason(String v){reason=v;}
 public AppointmentStatus getStatus(){return status;} public void setStatus(AppointmentStatus v){status=v;}
}