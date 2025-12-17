
package com.wait.killer.pb.campaign.service.impl;

import com.wait.killer.pb.campaign.entity.Campaign;
import com.wait.killer.pb.campaign.enums.*;
import com.wait.killer.pb.campaign.repository.CampaignRepository;
import com.wait.killer.pb.campaign.rules.*;
import com.wait.killer.pb.campaign.service.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CampaignServiceImpl implements CampaignService {

    @Autowired
    private CampaignRepository repo;
    @Autowired
    private CampaignRuleEvaluator evaluator;
    private static final Logger LOGGER = LoggerFactory.getLogger(CampaignServiceImpl.class);

    public CampaignServiceImpl(CampaignRepository r, CampaignRuleEvaluator e){
        this.repo=r; this.evaluator=e;
    }

    public Optional<Campaign> getApplicableCampaign(
            CampaignDimension dimension, CampaignContext context){

        return repo.findByDimensionAndStatus(
                dimension.name(), CampaignStatus.ENABLED.name())
            .stream()
            .filter(c -> evaluator.matches(c, context))
            .sorted(Comparator
                .comparing(Campaign::getPriority).reversed()
                .thenComparing(Campaign::getDiscountPercentage).reversed())
            .findFirst();
    }
}
