package tech.task.gpsolutions.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import tech.task.gpsolutions.dto.HotelDto;
import tech.task.gpsolutions.entity.AddressEntity;
import tech.task.gpsolutions.entity.HotelEntity;
import tech.task.gpsolutions.entity.embedded.Contact;
import tech.task.gpsolutions.repository.HotelH2Repository;

import java.util.List;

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

        List<HotelDto> hotels = service.getAllHotels();

        Assertions.assertEquals(1, hotels.size());
        Assertions.assertEquals(1L, hotels.getFirst().id());
        Assertions.assertEquals("+375 17 309-80-00", hotels.getFirst().phone());
        Mockito.verify(repository, Mockito.times(1)).findAll();
    }
}
