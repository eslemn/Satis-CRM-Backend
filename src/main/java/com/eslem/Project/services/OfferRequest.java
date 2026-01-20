package com.eslem.Project.services;

import lombok.Data;

@Data
public class OfferRequest {
    // String productName; -> SİLDİK
    // Double price;       -> SİLDİK (Veritabanından otomatik çekeceğiz)

    private Long productId;     // YENİ: Kullanıcı sadece ID gönderecek (Örn: 1)
    private Integer customerId; // Kime satıyoruz?
    private Integer taxRate;    // KDV oranı
}