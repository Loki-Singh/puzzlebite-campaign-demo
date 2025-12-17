
package com.wait.killer.pb.campaign;

import com.wait.killer.pb.campaign.entity.*;
import com.wait.killer.pb.campaign.rules.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CampaignRuleEvaluatorTest {

    private final CampaignRuleEvaluator evaluator = new CampaignRuleEvaluator();

    @Test
    void testCityRuleMatch() {
        CampaignRule rule = new CampaignRuleTestBuilder()
                .withType("CITY")
                .withValue("PUNE")
                .build();

        Campaign campaign = new CampaignTestBuilder()
                .withRules(List.of(rule))
                .build();

        CampaignContext ctx =
                CampaignContext.of("PUNE", LocalDateTime.now());

        assertTrue(evaluator.matches(campaign, ctx));
    }

    @Test
    void testDateRangeMatch() {
        CampaignRule rule = new CampaignRuleTestBuilder()
                .withType("DATE_RANGE")
                .withValue("2020-01-01|2099-01-01")
                .build();

        Campaign campaign = new CampaignTestBuilder()
                .withRules(List.of(rule))
                .build();

        assertTrue(evaluator.matches(
                campaign,
                CampaignContext.of("ANY", LocalDateTime.now())
        ));
    }

    @Test
    void testDayOfWeekMatch() {
        String today = LocalDateTime.now().getDayOfWeek().name();

        CampaignRule rule = new CampaignRuleTestBuilder()
                .withType("DAY_OF_WEEK")
                .withValue(today)
                .build();

        Campaign campaign = new CampaignTestBuilder()
                .withRules(List.of(rule))
                .build();

        assertTrue(evaluator.matches(
                campaign,
                CampaignContext.of("ANY", LocalDateTime.now())
        ));
    }

    @Test
    void testTimeRangeMatch() {
        LocalDateTime now = LocalDateTime.now();
        String range = now.minusMinutes(1).toLocalTime() + "|" +
                       now.plusMinutes(1).toLocalTime();

        CampaignRule rule = new CampaignRuleTestBuilder()
                .withType("TIME_RANGE")
                .withValue(range)
                .build();

        Campaign campaign = new CampaignTestBuilder()
                .withRules(List.of(rule))
                .build();

        assertTrue(evaluator.matches(
                campaign,
                CampaignContext.of("ANY", now)
        ));
    }

    @Test
    void testMultipleRulesAllMustMatch() {
        CampaignRule city = new CampaignRuleTestBuilder()
                .withType("CITY")
                .withValue("PUNE")
                .build();

        CampaignRule day = new CampaignRuleTestBuilder()
                .withType("DAY_OF_WEEK")
                .withValue(LocalDateTime.now().getDayOfWeek().name())
                .build();

        Campaign campaign = new CampaignTestBuilder()
                .withRules(List.of(city, day))
                .build();

        assertTrue(evaluator.matches(
                campaign,
                CampaignContext.of("PUNE", LocalDateTime.now())
        ));
    }
}
