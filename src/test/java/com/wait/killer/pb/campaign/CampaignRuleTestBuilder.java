
package com.wait.killer.pb.campaign;

import com.wait.killer.pb.campaign.entity.CampaignRule;

public class CampaignRuleTestBuilder {

    private String type;
    private String value;

    public CampaignRuleTestBuilder withType(String t) {
        this.type = t;
        return this;
    }

    public CampaignRuleTestBuilder withValue(String v) {
        this.value = v;
        return this;
    }

    public CampaignRule build() {
        CampaignRule r = new CampaignRule();
        try {
            var t = CampaignRule.class.getDeclaredField("ruleType");
            var v = CampaignRule.class.getDeclaredField("ruleValue");
            t.setAccessible(true);
            v.setAccessible(true);
            t.set(r, type);
            v.set(r, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return r;
    }
}
