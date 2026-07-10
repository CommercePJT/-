package com.example.commercebackoffice.domain.order.enums;

public enum OrderStatus {
    ORDERED,     // 주문 완료
    SHIPPING,    // 배송 중
    DELIVERED,   // 배송 완료
    CANCELED,    // 취소
}