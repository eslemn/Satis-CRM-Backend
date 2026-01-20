package com.eslem.Project.services.impl;

import com.eslem.Project.Entities.Customers;
import com.eslem.Project.Entities.Offer;
import com.eslem.Project.Entities.Product;
import com.eslem.Project.repository.CustomerRepository;
import com.eslem.Project.repository.OfferRepository;
import com.eslem.Project.repository.ProductRepository;
import com.eslem.Project.services.IOfferService;
import com.eslem.Project.services.OfferRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OfferServiceImpl implements IOfferService {

    private final OfferRepository offerRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public Offer createOffer(OfferRequest request) {
        Offer offer = new Offer();

        // 1. Müşteriyi Bul
        Customers customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Müşteri bulunamadı! ID: " + request.getCustomerId()));
        offer.setCustomer(customer);

        // 2. Ürünü Bul
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı! ID: " + request.getProductId()));

        offer.setProduct(product);

        // 3. Fiyatı Otomatik Çek
        offer.setPrice(product.getUnitPrice());
        offer.setTaxRate(request.getTaxRate());

        // 4. Toplam Tutar Hesaplama
        double total = offer.getPrice() + (offer.getPrice() * request.getTaxRate() / 100);
        offer.setTotalAmount(total);

        // 5. Kaydet
        return offerRepository.save(offer);
    } // <--- İŞTE BU PARANTEZ EKSİKTİ! (createOffer burada bitiyor)

    @Override
    public void approveOffer(Long offerId) {
        Offer offer = offerRepository.findById(offerId)
                .orElseThrow(() -> new RuntimeException("Teklif bulunamadı!"));

        offer.setIsApproved(true); // Teklifi onayla
        offerRepository.save(offer);
    }

} // <--- Bu da Class'ı kapatan parantez