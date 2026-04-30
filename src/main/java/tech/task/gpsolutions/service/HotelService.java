package tech.task.gpsolutions.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.dto.SaveHotelRequestDto;
import tech.task.gpsolutions.entity.HotelEntity;
import tech.task.gpsolutions.repository.HotelH2Repository;
import tech.task.gpsolutions.util.DtoMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
        return DtoMapper.hotelEntityToDetailsDto(repository.findById(id).orElseThrow());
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

    @Transactional
    public HotelSummaryDto saveHotel(SaveHotelRequestDto requestDto) {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setName(requestDto.name());
        hotelEntity.setDescription(requestDto.description());
        hotelEntity.setBrand(requestDto.brand());
        hotelEntity.setAddress(requestDto.addressEntity());
        hotelEntity.setContact(requestDto.contacts());
        hotelEntity.setArrivalTime(requestDto.arrivalTime());

        return DtoMapper.hotelEntityToDto(repository.save(hotelEntity));
    }

    @Transactional
    public void addAmenitiesToHotel(Long hotelId, List<String> newAmenities) {
        Optional<HotelEntity> hotel = repository.findById(hotelId);
        if (hotel.isPresent()) {
            HotelEntity hotelEntity = hotel.orElseThrow();
            ArrayList<String> currentAmenities = new ArrayList<>(hotelEntity.getAmenities());
            currentAmenities.addAll(newAmenities);
            hotelEntity.setAmenities(currentAmenities);
            repository.save(hotelEntity);
        }
    }

    public Map<String, Integer> getHistogram(String param) {
        List<Object[]> result = switch (param.toLowerCase()) {
            case "brand" -> repository.countByBrand();
            case "city" -> repository.countByCity();
            case "country" -> repository.countByCountry();
            case "amenities" -> repository.countByAmenities();
            default -> throw new IllegalArgumentException("Unsupported param: " + param);
        };

        return result.stream()
                .collect(Collectors.toMap(
                        r -> (String) r[0],
                        r -> (Integer) r[1]));
    }
}
