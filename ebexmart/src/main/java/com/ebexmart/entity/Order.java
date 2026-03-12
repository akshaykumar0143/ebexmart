package com.ebexmart.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_name", nullable = false)
    @Size(min = 8, max = 8)
    private String orderNumber;

    @DecimalMin(value = "0.01", inclusive = true, message = "amount cannot be zero")
    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "order_date")
    private LocalDate orderDate;


    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @PrePersist
    public void setOrderDate() {
        this.orderDate = LocalDate.now();
    }
}
