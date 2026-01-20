package com.eslem.Project.services;

import com.eslem.Project.Entities.Offer;

public interface IOfferService {
    Offer createOffer(OfferRequest request);
    void approveOffer(Long offerId);
}