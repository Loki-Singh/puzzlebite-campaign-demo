
package com.wait.killer.pb.campaign.rules;

import java.time.LocalDateTime;

public class CampaignContext {
    private String city;
    private LocalDateTime now;

    public String getCity(){return city;}
    public LocalDateTime getNow(){return now;}

    public static CampaignContext of(String city, LocalDateTime now){
        CampaignContext ctx=new CampaignContext();
        ctx.city=city;
        ctx.now=now;
        return ctx;
    }

    @Override
    public String toString() {
        return "CampaignContext{" +
                "city='" + city + '\'' +
                ", now=" + now +
                '}';
    }
}
