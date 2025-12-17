
package com.wait.killer.pb.campaign.service.impl;

import com.wait.killer.pb.campaign.dto.OfferPriceResponse;
import com.wait.killer.pb.campaign.entity.Campaign;
import com.wait.killer.pb.campaign.enums.CampaignDimension;
import com.wait.killer.pb.campaign.rules.CampaignContext;
import com.wait.killer.pb.campaign.service.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PricingServiceImpl implements PricingService {

    private final CampaignService campaignService;

    public PricingServiceImpl(CampaignService cs){ this.campaignService=cs; }

    public OfferPriceResponse calculateOfferPrice(
            BigDecimal basePrice, CampaignContext context){

        Optional<Campaign> campaign =
            campaignService.getApplicableCampaign(
                CampaignDimension.USER_OFFER_PRICE, context);

        if(campaign.isPresent()){
            int d = campaign.get().getDiscountPercentage();
            BigDecimal finalP =
                basePrice.subtract(
                    basePrice.multiply(BigDecimal.valueOf(d))
                             .divide(BigDecimal.valueOf(100)));
            return OfferPriceResponse.withCampaign(
                basePrice, finalP, campaign.get());
        }
        return OfferPriceResponse.noCampaign(basePrice);
    }
}
