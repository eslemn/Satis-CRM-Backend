package com.eslem.Project.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data; // BU SATIR ÇOK ÖNEMLİ! (Setter'ları bu oluşturur)
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data // Bu olmazsa setMetodları oluşmaz ve Service hata verir!
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Product extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "unit_price", nullable = false)
    private Double unitPrice;

    @Column(name = "stock_amount")
    private Integer stockAmount;
}