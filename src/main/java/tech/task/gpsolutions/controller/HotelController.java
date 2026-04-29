package tech.task.gpsolutions.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelDto;
import tech.task.gpsolutions.service.HotelService;

import java.util.List;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController {
    private final HotelService service;

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelDto>> allHotels() {
        List<HotelDto> hotels = service.getAllHotels();
        return new ResponseEntity<>(hotels, HttpStatus.OK);
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelDetailsDto> hotel(@PathVariable Long id) {
        HotelDetailsDto dto = service.getHotelById(id);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
}
