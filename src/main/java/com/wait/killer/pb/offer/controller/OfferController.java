
package com.wait.killer.pb.offer.controller;

import com.wait.killer.pb.campaign.rules.CampaignContext;
import com.wait.killer.pb.campaign.service.PricingService;
import com.wait.killer.pb.campaign.dto.OfferPriceResponse;
import com.wait.killer.pb.offer.exception.PBResourceNotFoundCustomException;
import com.wait.killer.pb.offer.repository.OfferRepository;
import com.wait.killer.pb.venue.repository.VenueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/mobile/venues")
public class OfferController {
@Autowired
private PricingService pricingService;
@Autowired
private VenueRepository venueRepo;
@Autowired
private OfferRepository offerRepo;

private static final Logger LOGGER = LoggerFactory.getLogger(OfferController.class);

    public OfferController(PricingService ps, VenueRepository vr, OfferRepository or){
        this.pricingService=ps; this.venueRepo=vr; this.offerRepo=or;
    }

    @GetMapping("/{venueId}/offers")
    public OfferPriceResponse getOffer(
            @PathVariable Long venueId,
            @RequestParam Long offerId){
        var venue = venueRepo.findById(venueId).orElseThrow(
                () -> new PBResourceNotFoundCustomException("Venue Not Found with ID: " + venueId)
        );
        var offer = offerRepo.findById(offerId).orElseThrow(
                () -> new PBResourceNotFoundCustomException("Offer Not Found with ID: " + offerId)
        );

        CampaignContext ctx =
            CampaignContext.of(venue.getCity(), LocalDateTime.now());
        LOGGER.info("getOffer({}, {}, {})", venueId, offerId, ctx);

        return pricingService.calculateOfferPrice(
            offer.getBasePrice(), ctx);
    }
}
