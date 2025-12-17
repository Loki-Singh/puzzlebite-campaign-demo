
package com.wait.killer.pb.campaign.service;
import com.wait.killer.pb.campaign.entity.Campaign;
import com.wait.killer.pb.campaign.enums.CampaignDimension;
import com.wait.killer.pb.campaign.rules.CampaignContext;
import java.util.Optional;
public interface CampaignService {
    Optional<Campaign> getApplicableCampaign(
        CampaignDimension dimension, CampaignContext context);
}
