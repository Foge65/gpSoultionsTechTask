package tech.task.gpsolutions.dto;

import tech.task.gpsolutions.entity.AddressEntity;
import tech.task.gpsolutions.entity.embedded.ArrivalTime;
import tech.task.gpsolutions.entity.embedded.Contact;

public record SaveHotelRequestDto(
        String name,
        String description,
        String brand,
        AddressEntity addressEntity,
        Contact contacts,
        ArrivalTime arrivalTime
) {
}
