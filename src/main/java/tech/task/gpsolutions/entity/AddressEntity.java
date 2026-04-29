package tech.task.gpsolutions.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "address")
@Getter
@Setter
public class AddressEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer houseNumber;

    @Column
    private String street;

    @Column
    private String city;

    @Column
    private String country;

    @Column
    private String postCode;
}
