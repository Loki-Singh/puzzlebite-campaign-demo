
package com.wait.killer.pb.campaign.entity;

import jakarta.persistence.*;

@Entity
@Table(name="campaign_rule")
public class CampaignRule {
    @Id @GeneratedValue
    private Long id;
    private String ruleType;
    private String ruleValue;

    @ManyToOne
    @JoinColumn(name="campaign_id")
    private Campaign campaign;

    public String getRuleType(){return ruleType;}
    public String getRuleValue(){return ruleValue;}
}
