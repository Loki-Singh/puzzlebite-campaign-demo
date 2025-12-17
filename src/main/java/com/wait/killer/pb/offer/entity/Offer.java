
package com.wait.killer.pb.offer.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="offers")
public class Offer {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private BigDecimal basePrice;
    public Long getId(){return id;}
    public BigDecimal getBasePrice(){return basePrice;}
}
