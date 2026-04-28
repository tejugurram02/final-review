package com.project.portal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // 🔥 MUST (fix reserved keyword issue)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String role;
    
    private String phone;
    private String address;
    private String ward;
    private String politicalParty;
    private String department;
    private String dob;

    // getters & setters
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getWard() { return ward; }
    public void setWard(String ward) { this.ward = ward; }

    public String getPoliticalParty() { return politicalParty; }
    public void setPoliticalParty(String politicalParty) { this.politicalParty = politicalParty; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
}