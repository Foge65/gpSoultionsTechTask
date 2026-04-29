package tech.task.gpsolutions.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.entity.HotelEntity;
import tech.task.gpsolutions.repository.HotelH2Repository;
import tech.task.gpsolutions.util.DtoMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelH2Repository repository;

    public List<HotelSummaryDto> getAllHotels() {
        List<HotelEntity> hotels = repository.findAll();
        return hotels.stream()
                .map(DtoMapper::hotelEntityToDto)
                .collect(Collectors.toList());
    }

    public HotelDetailsDto getHotelById(Long id) {
        HotelEntity hotelEntity = repository.findHotelEntityById(id);
        return DtoMapper.hotelEntityToDetailsDto(hotelEntity);
    }

    public List<HotelSummaryDto> searchHotels(String name, String brand, String city,
                                              String country, List<String> amenities) {
        List<HotelEntity> hotels = repository.searchHotels(
                name != null && !name.isEmpty() ? name : null,
                brand != null && !brand.isEmpty() ? brand : null,
                city != null && !city.isEmpty() ? city : null,
                country != null && !country.isEmpty() ? country : null,
                amenities != null && !amenities.isEmpty() ? amenities : null
        );

        return hotels.stream()
                .map(DtoMapper::hotelEntityToDto)
                .collect(Collectors.toList());
    }
}
