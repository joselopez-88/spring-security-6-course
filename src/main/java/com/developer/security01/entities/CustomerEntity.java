package com.developer.security01.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "customers")
@Data
public class CustomerEntity {

    @Id
    private Long id;
    private String email;
    @Column(name = "pwd")
    private String password;
    @Column(name = "role")
    private String rol;

}
