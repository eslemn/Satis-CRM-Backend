package com.eslem.Project.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "offers") // Doğru tablo ismimiz bu
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Offer extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- DEĞİŞİKLİK BURADA BAŞLIYOR ---

    // Eski "String productName" alanını sildik.
    // Yerine gerçek Ürün tablosuna bağlıyoruz:
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Fiyatı tutmaya devam ediyoruz (Ürünün o anki fiyatını dondurmak için)
    private Double price;

    // --- DEĞİŞİKLİK BİTTİ ---

    private Integer taxRate;
    private Double totalAmount;

    @Column(name = "is_approved")
    private Boolean isApproved = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customers customer;
}