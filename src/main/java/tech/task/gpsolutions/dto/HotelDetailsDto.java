package tech.task.gpsolutions.dto;

import tech.task.gpsolutions.entity.AddressEntity;
import tech.task.gpsolutions.entity.embedded.ArrivalTime;
import tech.task.gpsolutions.entity.embedded.Contact;

import java.util.List;

public record HotelDetailsDto(
        Long id,
        String name,
        String description,
        String brand,
        AddressEntity address,
        Contact contacts,
        ArrivalTime arrivalTime,
        List<String> amenities) {
}
