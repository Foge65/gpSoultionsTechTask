package tech.task.gpsolutions.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.dto.SaveHotelRequestDto;
import tech.task.gpsolutions.entity.AddressEntity;
import tech.task.gpsolutions.entity.HotelEntity;
import tech.task.gpsolutions.entity.embedded.ArrivalTime;
import tech.task.gpsolutions.entity.embedded.Contact;
import tech.task.gpsolutions.repository.HotelH2Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    HotelH2Repository repository;

    @InjectMocks
    HotelService service;

    @Test
    void getAllHotels_shouldReturnList() {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);
        hotelEntity.setName("DoubleTree by Hilton Minsk");
        hotelEntity.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...");

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setHouseNumber(9);
        addressEntity.setStreet("Pobediteley Avenue");
        addressEntity.setCity("Minsk");
        addressEntity.setPostCode("220004");
        addressEntity.setCountry("Belarus");
        hotelEntity.setAddress(addressEntity);

        Contact contact = new Contact();
        contact.setPhone("+375 17 309-80-00");
        hotelEntity.setContact(contact);

        Mockito.when(repository.findAll()).thenReturn(List.of(hotelEntity));

        List<HotelSummaryDto> hotels = service.getAllHotels();

        Assertions.assertEquals(1, hotels.size());
        Assertions.assertEquals(1L, hotels.getFirst().id());
        Assertions.assertEquals("+375 17 309-80-00", hotels.getFirst().phone());
        Mockito.verify(repository, Mockito.times(1)).findAll();
    }

    @Test
    void getHotelById_shouldReturnDto() {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);
        hotelEntity.setName("DoubleTree by Hilton Minsk");
        hotelEntity.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...");
        hotelEntity.setBrand("Hilton");

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setHouseNumber(9);
        addressEntity.setStreet("Pobediteley Avenue");
        addressEntity.setCity("Minsk");
        addressEntity.setCountry("Belarus");
        addressEntity.setPostCode("220004");
        hotelEntity.setAddress(addressEntity);

        Contact contact = new Contact();
        contact.setPhone("+375 17 309-80-00");
        contact.setEmail("doubletreeminsk.info@hilton.com");
        hotelEntity.setContact(contact);

        ArrivalTime arrivalTime = new ArrivalTime();
        arrivalTime.setCheckIn("14:00");
        arrivalTime.setCheckOut("12:00");
        hotelEntity.setArrivalTime(arrivalTime);

        List<String> amenities = List.of(
                "Free parking",
                "Free WiFi",
                "Non-smoking rooms",
                "Concierge",
                "On-site restaurant",
                "Fitness center",
                "Pet-friendly rooms",
                "Room service",
                "Business center",
                "Meeting rooms");
        hotelEntity.setAmenities(amenities);

        Mockito.when(repository.findById(hotelEntity.getId())).thenReturn(Optional.of(hotelEntity));

        HotelDetailsDto dto = service.getHotelById(1L);

        Assertions.assertEquals(1, hotelEntity.getId());
        Mockito.verify(repository, Mockito.times(1)).findById(1L);
        Assertions.assertEquals(1, dto.id());
        Assertions.assertEquals("DoubleTree by Hilton Minsk", dto.name());
        Assertions.assertEquals("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...", dto.description());
        Assertions.assertEquals("Hilton", dto.brand());
        Assertions.assertEquals(9, dto.address().getHouseNumber());
        Assertions.assertEquals("Pobediteley Avenue", dto.address().getStreet());
        Assertions.assertEquals("+375 17 309-80-00", dto.contacts().getPhone());
        Assertions.assertEquals("14:00", dto.arrivalTime().getCheckIn());
        Assertions.assertEquals(10, dto.amenities().size());
    }

    @Test
    void searchHotels_shouldReturnArray() {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);
        hotelEntity.setName("DoubleTree by Hilton Minsk");
        hotelEntity.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...");

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setHouseNumber(9);
        addressEntity.setStreet("Pobediteley Avenue");
        addressEntity.setCity("Minsk");
        addressEntity.setPostCode("220004");
        addressEntity.setCountry("Belarus");
        hotelEntity.setAddress(addressEntity);

        Contact contact = new Contact();
        contact.setPhone("+375 17 309-80-00");
        contact.setEmail("doubletreeminsk.info@hilton.com");
        hotelEntity.setContact(contact);

        List<String> amenities = List.of(
                "Free parking",
                "Free WiFi",
                "Non-smoking rooms",
                "Concierge",
                "On-site restaurant",
                "Fitness center",
                "Pet-friendly rooms",
                "Room service",
                "Business center",
                "Meeting rooms");
        hotelEntity.setAmenities(amenities);

        Mockito.when(repository.searchHotels(
                        hotelEntity.getName(),
                        hotelEntity.getBrand(),
                        addressEntity.getCity(),
                        addressEntity.getCountry(),
                        amenities))
                .thenReturn(List.of(hotelEntity));

        List<HotelSummaryDto> hotels = service.searchHotels(
                hotelEntity.getName(),
                hotelEntity.getBrand(),
                hotelEntity.getAddress().getCity(),
                hotelEntity.getAddress().getCountry(),
                amenities
        );

        Assertions.assertEquals(1, hotels.size());
        Mockito.verify(repository, Mockito.times(1)).searchHotels(
                hotelEntity.getName(),
                hotelEntity.getBrand(),
                hotelEntity.getAddress().getCity(),
                hotelEntity.getAddress().getCountry(),
                amenities
        );
        Assertions.assertEquals("+375 17 309-80-00", hotelEntity.getContact().getPhone());
        Assertions.assertEquals("220004", hotelEntity.getAddress().getPostCode());
    }

    @Test
    void saveHotel() {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);
        hotelEntity.setName("DoubleTree by Hilton Minsk");
        hotelEntity.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...");
        hotelEntity.setBrand("Hilton");

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setHouseNumber(9);
        addressEntity.setStreet("Pobediteley Avenue");
        addressEntity.setCity("Minsk");
        addressEntity.setCountry("Belarus");
        addressEntity.setPostCode("220004");
        hotelEntity.setAddress(addressEntity);

        Contact contact = new Contact();
        contact.setPhone("+375 17 309-80-00");
        contact.setEmail("doubletreeminsk.info@hilton.com");
        hotelEntity.setContact(contact);

        ArrivalTime arrivalTime = new ArrivalTime();
        arrivalTime.setCheckIn("14:00");
        arrivalTime.setCheckOut("12:00");
        hotelEntity.setArrivalTime(arrivalTime);

        SaveHotelRequestDto requestDto = new SaveHotelRequestDto(
                hotelEntity.getName(),
                hotelEntity.getDescription(),
                hotelEntity.getBrand(),
                hotelEntity.getAddress(),
                hotelEntity.getContact(),
                hotelEntity.getArrivalTime()
        );

        Mockito.when(repository.save(Mockito.any(HotelEntity.class))).thenReturn(hotelEntity);

        HotelSummaryDto hotelSummaryDto = service.saveHotel(requestDto);

        Mockito.verify(repository, Mockito.times(1)).save(Mockito.any(HotelEntity.class));
        Assertions.assertEquals(1L, hotelSummaryDto.id());
        Assertions.assertEquals("DoubleTree by Hilton Minsk", hotelSummaryDto.name());
        Assertions.assertEquals("220004", hotelEntity.getAddress().getPostCode());
        Assertions.assertEquals("14:00", hotelEntity.getArrivalTime().getCheckIn());
        Assertions.assertEquals("doubletreeminsk.info@hilton.com", hotelEntity.getContact().getEmail());
    }

    @Test
    void addAmenitiesToHotel() {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);

        List<String> amenities = List.of(
                "Free parking",
                "Free WiFi",
                "Room service",
                "Business center",
                "Meeting rooms",
                "Non-smoking rooms");
        hotelEntity.setAmenities(amenities);

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(hotelEntity));
        Mockito.when(repository.save(Mockito.any(HotelEntity.class))).thenReturn(hotelEntity);

        Assertions.assertEquals(6, hotelEntity.getAmenities().size());

        List<String> newAmenities = List.of(
                "Concierge",
                "On-site restaurant",
                "Fitness center",
                "Pet-friendly rooms"
        );
        service.addAmenitiesToHotel(hotelEntity.getId(), newAmenities);

        Assertions.assertEquals(10, hotelEntity.getAmenities().size());
    }

    @Test
    void histograms_shouldReturnCities() {
        List<Object[]> cities = List.of(
                new Object[]{"Minsk", 1},
                new Object[]{"Moskow", 2},
                new Object[]{"Mogilev", 1}
        );

        Mockito.when(repository.countByBrand()).thenReturn(cities);

        Map<String, Integer> result = service.getHistogram("brand");

        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(1, result.get("Minsk"));
        Assertions.assertEquals(1, result.get("Mogilev"));
    }

    @Test
    void histograms_shouldReturnAmenities() {
        List<Object[]> amenities = List.of(
                new Object[]{"Free parking", 1},
                new Object[]{"Free WiFi", 20},
                new Object[]{"Fitness center", 1}
        );

        Mockito.when(repository.countByAmenities()).thenReturn(amenities);

        Map<String, Integer> result = service.getHistogram("amenities");

        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(1, result.get("Free parking"));
        Assertions.assertEquals(20, result.get("Free WiFi"));
    }
}
