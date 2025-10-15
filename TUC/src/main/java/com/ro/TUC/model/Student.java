package com.ro.TUC.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;




@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;              // Surname
    private String parentName;           // Parent Name
    private String email;                // Email
    private LocalDate joinBatchDate;     // Batch Join Date
    private Double feesPaidAtAdmission;  // Fees paid at admission
    private String imgPath;              // Path to student image
    private String phoneNumber;          // Student phone
    private String parentPhoneNumber;    // Parent phone

    @Column(length = 500)
    private String address;              // Address
    private LocalDate dateOfBirth;       // Date of Birth
    private String aadharCardImgPath;// Path to Aadhar image
    private String feesPaidScreenshot; //fees paia screen shot

    @Column(length = 1000)
    private String description;          // Description / notes about student

    // Relation with Batch (Many students in one batch)
    @ManyToOne
    @JoinColumn(name = "batch_id")
    private Batch batch;
}