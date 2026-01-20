package com.eslem.Project.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customers extends BaseEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_Name" , nullable = false)
    private String firstName;

    @Column(name = "last_Name" , nullable = false)
    private String lastName;

    @Column(name = "mail" , nullable = false)
    private String mail;

    @Column(name = "phone_Number" , nullable = false)
    private String phoneNumber;

}
