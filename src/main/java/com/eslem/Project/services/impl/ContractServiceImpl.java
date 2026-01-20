package com.eslem.Project.services.impl;

import com.eslem.Project.Entities.Contract;
import com.eslem.Project.Entities.Offer;
import com.eslem.Project.repository.ContractRepository;
import com.eslem.Project.repository.OfferRepository;
import com.eslem.Project.services.ContractRequest;
import com.eslem.Project.services.IContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements IContractService {

    private final ContractRepository contractRepository;
    private final OfferRepository offerRepository;

    @Override
    public Contract createContract(ContractRequest request) {
        // 1. İlgili Teklifi Veritabanından Bul
        Offer offer = offerRepository.findById(request.getOfferId())
                .orElseThrow(() -> new RuntimeException("Teklif bulunamadı! ID: " + request.getOfferId()));

        // --- KURAL 1: ONAY KONTROLÜ ---
        // Eğer teklif onaylanmamışsa (isApproved = false), sözleşme sürecini durdur.
        if (!offer.getIsApproved()) {
            throw new RuntimeException("HATA: Bu teklif henüz onaylanmamış! Önce teklifin onaylanması gerekiyor.");
        }

        // --- KURAL 2: İMZA KONTROLÜ ---
        // Kullanıcı imza göndermediyse hata ver.
        if (request.getSignature() == null || request.getSignature().trim().isEmpty()) {
            throw new RuntimeException("HATA: Sözleşme oluşturmak için imza zorunludur!");
        }

        // 3. Kontroller geçildi, Sözleşme nesnesini oluştur
        Contract contract = new Contract();
        contract.setOffer(offer); // Sözleşmeyi teklife bağla
        contract.setDescription(request.getDescription());
        contract.setSignature(request.getSignature()); // İmzayı kaydet

        // 4. Benzersiz bir sözleşme kodu üret (Örn: CNT-A1B2C3D4)
        String code = "CNT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        contract.setContractCode(code);

        // 5. Veritabanına Kaydet ve Dön
        return contractRepository.save(contract);
    }
}