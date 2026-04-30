package tech.task.gpsolutions.controller;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.dto.SaveHotelRequestDto;
import tech.task.gpsolutions.entity.AddressEntity;
import tech.task.gpsolutions.entity.HotelEntity;
import tech.task.gpsolutions.entity.embedded.ArrivalTime;
import tech.task.gpsolutions.entity.embedded.Contact;
import tech.task.gpsolutions.service.HotelService;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@WebMvcTest(HotelController.class)
public class HotelControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    HotelService service;

    @Test
    void hotel_shouldReturnArray() throws Exception {
        HotelSummaryDto dto1 = new HotelSummaryDto(
                1L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );
        HotelSummaryDto dto2 = new HotelSummaryDto(
                2L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );
        Mockito.when(service.getAllHotels()).thenReturn(List.of(dto1, dto2));

        mvc.perform(MockMvcRequestBuilders.get("/property-view/hotels")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
                .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(2))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].id").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("DoubleTree by Hilton Minsk"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].description").value("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ..."))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].address").value("9 Pobediteley Avenue, Minsk, 220004, Belarus"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].phone").value("+375 17 309-80-00"))
                .andExpect(MockMvcResultMatchers.jsonPath("$[1].id").value(2));
    }

    @Test
    void hotelDetails_shouldReturnObject() throws Exception {
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setHouseNumber(9);
        addressEntity.setStreet("Pobediteley Avenue");
        addressEntity.setCity("Minsk");
        addressEntity.setCountry("Belarus");
        addressEntity.setPostCode("220004");

        Contact contacts = new Contact();
        contacts.setPhone("+375 17 309-80-00");
        contacts.setEmail("doubletreeminsk.info@hilton.com");

        ArrivalTime arrivalTime = new ArrivalTime();
        arrivalTime.setCheckIn("14:00");
        arrivalTime.setCheckOut("12:00");

        List<String> amenities = List.of("Free parking",
                "Free WiFi",
                "Non-smoking rooms",
                "Concierge",
                "On-site restaurant",
                "Fitness center",
                "Pet-friendly rooms",
                "Room service",
                "Business center",
                "Meeting rooms");

        HotelDetailsDto dto = new HotelDetailsDto(
                1L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "Hilton",
                addressEntity,
                contacts,
                arrivalTime,
                amenities
        );

        Mockito.when(service.getHotelById(1L)).thenReturn(dto);

        mvc.perform(MockMvcRequestBuilders.get("/property-view/hotels/{id}", 1L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isMap())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1L))
                .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("DoubleTree by Hilton Minsk"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.address.id").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$.address.houseNumber").value(9))
                .andExpect(MockMvcResultMatchers.jsonPath("$.contacts.phone").value("+375 17 309-80-00"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.arrivalTime.checkIn").value("14:00"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.amenities.size()").value(10))
                .andExpect(MockMvcResultMatchers.jsonPath("$.amenities[1]").value("Free WiFi"));
    }

    @Test
    void searchHotels() throws Exception {
        HotelSummaryDto dto = new HotelSummaryDto(
                1L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );

        Mockito.when(service.searchHotels(
                        null,
                        null,
                        null,
                        null,
                        null))
                .thenReturn(List.of(dto));

        mvc.perform(MockMvcRequestBuilders.get("/property-view/search")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
                .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$[0].address").value("9 Pobediteley Avenue, Minsk, 220004, Belarus"));
    }

    @Test
    void saveHotel() throws Exception {
        HotelEntity hotelEntity = new HotelEntity();
        hotelEntity.setId(1L);
        hotelEntity.setName("DoubleTree by Hilton Minsk");
        hotelEntity.setDescription("The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...");
        hotelEntity.setBrand("Hilton");

        SaveHotelRequestDto requestDto = new SaveHotelRequestDto(
                hotelEntity.getName(),
                hotelEntity.getDescription(),
                hotelEntity.getBrand(),
                hotelEntity.getAddress(),
                hotelEntity.getContact(),
                hotelEntity.getArrivalTime()
        );

        HotelSummaryDto responseDto = new HotelSummaryDto(
                1L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );

        Mockito.when(service.saveHotel(Mockito.any(SaveHotelRequestDto.class))).thenReturn(responseDto);

        mvc.perform(MockMvcRequestBuilders.post("/property-view/hotels")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(requestDto))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$").isMap())
                .andExpect(MockMvcResultMatchers.jsonPath("$.address").value("9 Pobediteley Avenue, Minsk, 220004, Belarus"));
    }

    @Test
    void addAmenitiesToHotel() throws Exception {
        List<String> newAmenities = List.of(
                "Concierge",
                "On-site restaurant",
                "Fitness center",
                "Pet-friendly rooms"
        );

        mvc.perform(MockMvcRequestBuilders.post("/property-view/hotels/{id}/amenities", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(newAmenities))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNoContent());

        Mockito.verify(service).addAmenitiesToHotel(1L, newAmenities);
    }

    @Test
    void histograms_shouldReturnCities() throws Exception {
        Map<String, Integer> cities = Map.of(
                "Minsk", 1,
                "Moscow", 2,
                "Mogilev", 1
        );

        Mockito.when(service.getHistogram("city")).thenReturn(cities);

        mvc.perform(MockMvcRequestBuilders.get("/property-view/histogram/city"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.Minsk").value(1))
                .andExpect(MockMvcResultMatchers.jsonPath("$.Mogilev").value(1));
    }

    @Test
    void histograms_shouldReturnAmenities() throws Exception {
        Map<String, Integer> amenities = Map.of(
                "Free parking", 1,
                "Free WiFi", 20,
                "Fitness center", 1
        );

        Mockito.when(service.getHistogram("amenities")).thenReturn(amenities);

        mvc.perform(MockMvcRequestBuilders.get("/property-view/histogram/amenities"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.['Free WiFi']").value(20));
    }
}
