
package com.wait.killer.pb.campaign.service;
import com.wait.killer.pb.campaign.dto.OfferPriceResponse;
import com.wait.killer.pb.campaign.rules.CampaignContext;
import java.math.BigDecimal;
public interface PricingService {
    OfferPriceResponse calculateOfferPrice(
        BigDecimal basePrice, CampaignContext context);
}
