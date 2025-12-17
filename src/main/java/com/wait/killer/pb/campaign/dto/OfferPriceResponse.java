
package com.wait.killer.pb.campaign.dto;

import com.wait.killer.pb.campaign.entity.Campaign;
import java.math.BigDecimal;

public class OfferPriceResponse {
    public BigDecimal basePrice;
    public BigDecimal finalPrice;
    public boolean campaignApplied;
    public String campaignName;
    public Integer discountPercent;

    public static OfferPriceResponse withCampaign(
            BigDecimal base, BigDecimal finalP, Campaign c){
        OfferPriceResponse r=new OfferPriceResponse();
        r.basePrice=base; r.finalPrice=finalP;
        r.campaignApplied=true;
        r.campaignName=c.getName();
        r.discountPercent=c.getDiscountPercentage();
        return r;
    }

    public static OfferPriceResponse noCampaign(BigDecimal base){
        OfferPriceResponse r=new OfferPriceResponse();
        r.basePrice=base; r.finalPrice=base;
        r.campaignApplied=false;
        return r;
    }
}
