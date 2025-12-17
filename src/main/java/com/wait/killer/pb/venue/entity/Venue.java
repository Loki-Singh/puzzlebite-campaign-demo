
package com.wait.killer.pb.venue.entity;

import jakarta.persistence.*;

@Entity
@Table(name="venues")
public class Venue {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private String city;
    public Long getId(){return id;}
    public String getCity(){return city;}
}
