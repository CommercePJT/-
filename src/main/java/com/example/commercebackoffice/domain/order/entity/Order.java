package com.example.commercebackoffice.domain.order.entity;

import com.example.commercebackoffice.common.entity.BaseEntity;
import com.example.commercebackoffice.domain.admin.entity.Admin;
import com.example.commercebackoffice.domain.customer.entity.Customer;
import com.example.commercebackoffice.domain.order.enums.OrderStatus;
import com.example.commercebackoffice.domain.product.entity.Product;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "orders")
public class Order extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 주문 번호
    @Column(nullable = false, unique = true)
    private String orderNumber;

    // 주문 상태
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    // 총 주문 금액
    @Column(nullable = false)
    private int totalPrice;

    // 주문 취소 사유
    @Column(length = 255)
    private String cancelReason;

    // 주문 수량
    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private int unitPrice;

    // 고객
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    //상품
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    //관리자
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;

    public Order(
            String orderNumber,
            OrderStatus status,
            int totalPrice,
            int quantity,
            int unitPrice,
            Customer customer,
            Product product,
            Admin admin
    ) {
        this.orderNumber = orderNumber;
        this.status = status;
        this.totalPrice = totalPrice;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.customer = customer;
        this.product = product;
        this.admin = admin;
    }

    public void updateStatus(OrderStatus status) {
        this.status = status;
    }

    public void cancel(String cancelReason) {
        this.status = OrderStatus.CANCELED;
        this.cancelReason = cancelReason;
    }
}