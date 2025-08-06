package com.live_coding.demo.owners;

import com.live_coding.demo.houses.House;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="owners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String surname;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToMany (mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<House> houses;
}
