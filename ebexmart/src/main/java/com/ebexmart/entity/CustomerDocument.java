package com.ebexmart.entity;

import com.ebexmart.utils.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "customers")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDocument {

        @Id
        private String id; // ObjectId as String

        private String customerCode;

        @NotBlank
        private String name;

        private Long mobileNumber;

        @Email
        private String email;

        private String  status;

        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        private LocalDateTime createdAt;

}
