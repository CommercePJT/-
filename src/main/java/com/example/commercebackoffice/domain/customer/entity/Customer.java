package com.example.commercebackoffice.domain.customer.entity;

import com.example.commercebackoffice.common.entity.BaseEntity;
import com.example.commercebackoffice.domain.customer.enums.CustomerStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Entity
@Table(name = "customers")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Customer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, unique = true, length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerStatus status;



    public void updateProfile(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public void changeStatus(CustomerStatus status) {
        this.status = status;
    }

    public void delete() {
        this.status = CustomerStatus.DELETED; // Admin, Product도 동일 패턴
    }
}