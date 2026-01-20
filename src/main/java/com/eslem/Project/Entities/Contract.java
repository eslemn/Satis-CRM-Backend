package com.eslem.Project.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "contracts")
@Data  // <--- BU OLMAZSA "set..." METODLARI ÇALIŞMAZ!
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Contract extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Sözleşme Kodu
    @Column(name = "contract_code", unique = true, nullable = false)
    private String contractCode;

    // İlişkili Teklif
    @OneToOne
    @JoinColumn(name = "offer_id", nullable = false)
    private Offer offer;

    // Açıklama
    @Column(name = "description")
    private String description;

    // İmza (Hatanın sebeplerinden biri bu alanın eksik olmasıydı)
    @Column(name = "signature", nullable = false)
    private String signature;
}