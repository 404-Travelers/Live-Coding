package com.live_coding.demo.houses;

import com.live_coding.demo.owners.Owner;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "houses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class House {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (nullable = false, unique = true)
    private String address;

    @Column (nullable = false)
    private String city;

    @Column (nullable = false)
    private String country;

    @Column (nullable = false)
    private String postalCode;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;
}
