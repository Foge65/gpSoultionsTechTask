package tech.task.gpsolutions.util;

import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.entity.HotelEntity;

public class DtoMapper {
    public static HotelSummaryDto hotelEntityToDto(HotelEntity entity) {
        return new HotelSummaryDto(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getAddress().getHouseNumber() + " " + entity.getAddress().getStreet() + ", " +
                        entity.getAddress().getCity() + ", " + entity.getAddress().getPostCode() + ", " +
                        entity.getAddress().getCountry(),
                entity.getContact().getPhone());
    }

    public static HotelDetailsDto hotelEntityToDetailsDto(HotelEntity entity) {
        return new HotelDetailsDto(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getBrand(),
                entity.getAddress(),
                entity.getContact(),
                entity.getArrivalTime(),
                entity.getAmenities()
        );
    }
}
