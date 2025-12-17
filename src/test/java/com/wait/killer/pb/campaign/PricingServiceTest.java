
package com.wait.killer.pb.campaign;

import com.wait.killer.pb.campaign.dto.OfferPriceResponse;
import com.wait.killer.pb.campaign.entity.Campaign;
import com.wait.killer.pb.campaign.enums.CampaignDimension;
import com.wait.killer.pb.campaign.rules.CampaignContext;
import com.wait.killer.pb.campaign.service.*;
import com.wait.killer.pb.campaign.service.impl.PricingServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PricingServiceTest {

    @Test
    void testPriceWithCampaignApplied() {
        Campaign mockCampaign = Mockito.mock(Campaign.class);
        when(mockCampaign.getDiscountPercentage()).thenReturn(25);
        when(mockCampaign.getName()).thenReturn("Early Bird");

        CampaignService campaignService = mock(CampaignService.class);
        when(campaignService.getApplicableCampaign(
                eq(CampaignDimension.USER_OFFER_PRICE),
                any()))
            .thenReturn(Optional.of(mockCampaign));

        PricingService pricingService =
                new PricingServiceImpl(campaignService);

        OfferPriceResponse resp =
                pricingService.calculateOfferPrice(
                        BigDecimal.valueOf(40),
                        CampaignContext.of("PUNE", LocalDateTime.now()));

        assertTrue(resp.campaignApplied);
        assertEquals(BigDecimal.valueOf(30), resp.finalPrice);
    }

    @Test
    void testPriceWithoutCampaign() {
        CampaignService campaignService = mock(CampaignService.class);
        when(campaignService.getApplicableCampaign(any(), any()))
                .thenReturn(Optional.empty());

        PricingService pricingService =
                new PricingServiceImpl(campaignService);

        OfferPriceResponse resp =
                pricingService.calculateOfferPrice(
                        BigDecimal.valueOf(40),
                        CampaignContext.of("ANY", LocalDateTime.now()));

        assertFalse(resp.campaignApplied);
        assertEquals(BigDecimal.valueOf(40), resp.finalPrice);
    }
}
