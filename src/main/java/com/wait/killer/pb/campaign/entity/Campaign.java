
package com.wait.killer.pb.campaign.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="campaign")
public class Campaign {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private String dimension;
    private Integer discountPercentage;
    private Integer priority;
    private String status;

    @OneToMany(mappedBy="campaign", fetch=FetchType.EAGER)
    private List<CampaignRule> rules;

    public String getName(){return name;}
    public Integer getDiscountPercentage(){return discountPercentage;}
    public Integer getPriority(){return priority;}
    public String getDimension(){return dimension;}
    public List<CampaignRule> getRules(){return rules;}
}
