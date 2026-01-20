package com.eslem.Project.controller;

import com.eslem.Project.Entities.Offer;
import com.eslem.Project.services.IOfferService;
import com.eslem.Project.services.OfferRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController // 1. Bu sınıfın dış dünyadan istek karşılayacağını belirtir
@RequestMapping("/offers") // 2. Bu servise "localhost:8080/offers" adresiyle ulaşılacak
@RequiredArgsConstructor // 3. Service katmanını otomatik bağlar (Injection)
public class OfferController {

    private final IOfferService offerService;

    // POST İsteği: Yeni teklif oluşturmak için
    // Adres: localhost:8080/offers/create
    @PostMapping("/create")
    public Offer createOffer(@RequestBody OfferRequest request) {
        // Frontend'den gelen isteği Service katmanına ilet:
        return offerService.createOffer(request);
    }
    @PutMapping("/{id}/approve")
    public void approveOffer(@PathVariable Long id) {
        offerService.approveOffer(id);
    }
}