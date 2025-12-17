
package com.wait.killer.pb.campaign.repository;
import com.wait.killer.pb.campaign.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CampaignRepository extends JpaRepository<Campaign,Long>{
    List<Campaign> findByDimensionAndStatus(String dimension,String status);
}
