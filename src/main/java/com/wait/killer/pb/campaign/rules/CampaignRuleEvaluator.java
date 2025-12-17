
package com.wait.killer.pb.campaign.rules;

import com.wait.killer.pb.campaign.entity.*;
import com.wait.killer.pb.campaign.enums.CampaignRuleType;
import java.time.*;
import java.util.Arrays;
import org.springframework.stereotype.Component;

@Component
public class CampaignRuleEvaluator {

    public boolean matches(Campaign campaign, CampaignContext ctx){
        for(CampaignRule rule: campaign.getRules()){
            if(!evaluate(rule, ctx)) return false;
        }
        return true;
    }

    private boolean evaluate(CampaignRule rule, CampaignContext ctx){
        switch(CampaignRuleType.valueOf(rule.getRuleType())){
            case CITY:
                return rule.getRuleValue().equalsIgnoreCase(ctx.getCity());
            case DATE_RANGE:
                String[] d=rule.getRuleValue().split("\\|");
                LocalDate today=ctx.getNow().toLocalDate();
                return !today.isBefore(LocalDate.parse(d[0])) &&
                       !today.isAfter(LocalDate.parse(d[1]));
            case DAY_OF_WEEK:
                return Arrays.asList(rule.getRuleValue().split(","))
                        .contains(ctx.getNow().getDayOfWeek().name());
            case TIME_RANGE:
                String[] t=rule.getRuleValue().split("\\|");
                LocalTime now=ctx.getNow().toLocalTime();
                return !now.isBefore(LocalTime.parse(t[0])) &&
                       !now.isAfter(LocalTime.parse(t[1]));
        }
        return false;
    }
}
