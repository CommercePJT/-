package com.example.commercebackoffice.domain.product.entity;

import com.example.commercebackoffice.common.entity.BaseEntity;
import com.example.commercebackoffice.domain.admin.entity.Admin;
import com.example.commercebackoffice.domain.product.enums.Category;
import com.example.commercebackoffice.domain.product.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "products")
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 상품명
    @Column(nullable = false)
    private String name;

    // 상품 설명
    @Column(columnDefinition = "TEXT")
    private String description;

    // 가격
    @Column(nullable = false)
    private int price;

    // 재고
    @Column(nullable = false)
    private int stock;

    // 카테고리
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    // 상품 상태
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_id")
    private Admin admin;


    public Product(
            String name,
            String description,
            int price,
            int stock,
            Category category,
            ProductStatus status,
            Admin admin
    ) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.status = status;
        this.admin = admin;
    }

    // 상품 정보 수정 (상품명, 카테고리, 가격만 수정 가능)
    public void updateInfo(String name, Category category, int price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    // 재고 변경 + 상태 자동 전환
    // 단종 상태는 재고와 무관하게 유지, 그 외엔 재고 0 이하면 품절, 1 이상이면 판매중
    public void changeStock(int stock) {
        this.stock = stock;
        if (this.status == ProductStatus.STOPPED) {
            return;
        }
        this.status = (stock <= 0) ? ProductStatus.SOLD_OUT : ProductStatus.ON_SALE;
    }

    // 상품 상태 수동 변경 (예: 단종 처리)
    public void changeStatus(ProductStatus status) {
        this.status = status;
    }

    public void delete() {
        this.status = ProductStatus.DELETED; // Admin, Product도 동일 패턴
    }
}