
package com.wait.killer.pb.campaign;

import com.wait.killer.pb.campaign.entity.*;
import java.util.List;

public class CampaignTestBuilder {

    private List<CampaignRule> rules;

    public CampaignTestBuilder withRules(List<CampaignRule> rules) {
        this.rules = rules;
        return this;
    }

    public Campaign build() {
        Campaign c = new Campaign();
        try {
            var f = Campaign.class.getDeclaredField("rules");
            f.setAccessible(true);
            f.set(c, rules);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return c;
    }
}
