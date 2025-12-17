
package com.wait.killer.pb.offer.entity;

import jakarta.persistence.*;

//@Entity
//@Table(name="venue_available_offers")
public class VenueOffer {
  //  @Id @GeneratedValue
    private Long id;
    private Long venueId;
    private Long offerId;
    public Long getVenueId(){return venueId;}
    public Long getOfferId(){return offerId;}
}
