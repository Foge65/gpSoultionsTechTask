package tech.task.gpsolutions.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import tech.task.gpsolutions.entity.embedded.ArrivalTime;
import tech.task.gpsolutions.entity.embedded.Contact;

import java.util.List;

@Entity
@Table(name = "hotel")
@Getter
@Setter
public class HotelEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String description;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id")
    private AddressEntity address;

    @Column
    private String brand;

    @Embedded
    private Contact contact;

    @Embedded
    private ArrivalTime arrivalTime;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hotel_amenities", joinColumns = @JoinColumn(name = "hotel_id"))
    @Column(name = "amenity")
    private List<String> amenities;
}
