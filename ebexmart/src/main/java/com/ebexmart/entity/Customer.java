package com.ebexmart.entity;

import com.ebexmart.utils.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
/** {   -> Json for post request (customer)
 "customerCode": "RPAKAS",
 "name": "AKASH Kumar",
 "mobileNumber": 790928331,
 "email": "akash.kumar@example.com",
 "status": "INACTIVE",
 "createdAt": "2011-01-25T14:45:30"
 }
*/

     @Entity
    @Table(name = "customer")
    @Data
    public class Customer {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "id")
        private long id;

        @Column(name = "customer_code", nullable = false, length = 6, unique = true)
        private String customerCode;

        @NotBlank(message = "Name cannot be null")
        @Size(min = 3, max = 50, message = "name length should be between 3 to 50")
        @Column(name = "name", nullable = false)
        private String name;

        @Column(name = "mobile_number", nullable = false)
        private Long mobileNumber;

        @Column(name = "email_id", nullable = false)
        @Email(message = "Enter valid Email")
        private String email;

        @Enumerated(EnumType.STRING)
        @Column(name = "status", nullable = false)
        private Status status;

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss") @Column(name = "created_at")
        private LocalDateTime createdAt;

        @JsonIgnore
        @OneToMany(mappedBy = "customer")
        private List<Order> orders;

    public Customer(long id, String customerCode, String name, Long mobileNumber, Status status, LocalDateTime createdAt, String email) {
        this.id = id;
        this.customerCode = customerCode;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.status = status;
        this.createdAt = createdAt;
        this.email = email;
    }

    public Customer() {

    }
}
