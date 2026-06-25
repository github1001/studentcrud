package com.example.studentcrud.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is required")
    @Size(max = 45)
    private String name;

    @Size(max = 45)
    private String address;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "M|F", message = "Gender must be M or F")
    private String gender = "M";

    @Past(message = "Date of birth must be in the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    @Email(message = "Invalid email format")
    @Size(max = 45)
    private String email;

    @Pattern(regexp = "^[0-9+\\- ]{7,15}$", message = "Invalid mobile number")
    private String mobile;

    @Pattern(regexp = "^[0-9+\\- ]{7,15}$", message = "Invalid phone number")
    private String phone;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}