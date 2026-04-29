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
import tech.task.gpsolutions.dto.HotelDto;
import tech.task.gpsolutions.service.HotelService;

import java.util.List;

@WebMvcTest(HotelController.class)
public class HotelControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    HotelService service;

    @Test
    void hotel_shouldReturnArray() throws Exception {
        HotelDto dto1 = new HotelDto(
                1L,
                "DoubleTree by Hilton Minsk",
                "The DoubleTree by Hilton Hotel Minsk offers 193 luxurious rooms in the Belorussian capital and stunning views of Minsk city from the hotel's 20th floor ...",
                "9 Pobediteley Avenue, Minsk, 220004, Belarus",
                "+375 17 309-80-00"
        );
        HotelDto dto2 = new HotelDto(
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
}
