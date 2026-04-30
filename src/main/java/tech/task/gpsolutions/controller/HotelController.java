package tech.task.gpsolutions.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.task.gpsolutions.dto.HotelDetailsDto;
import tech.task.gpsolutions.dto.HotelSummaryDto;
import tech.task.gpsolutions.dto.SaveHotelRequestDto;
import tech.task.gpsolutions.service.HotelService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController {
    private final HotelService service;

    @GetMapping("/hotels")
    public ResponseEntity<List<HotelSummaryDto>> allHotels() {
        return ResponseEntity.ok(service.getAllHotels());
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<HotelDetailsDto> hotel(@PathVariable Long id) {
        return ResponseEntity.ok(service.getHotelById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<HotelSummaryDto>> searchHotel(@RequestParam(required = false) String name,
                                                             @RequestParam(required = false) String brand,
                                                             @RequestParam(required = false) String city,
                                                             @RequestParam(required = false) String country,
                                                             @RequestParam(required = false) List<String> amenities) {
        return ResponseEntity.ok(service.searchHotels(name, brand, city, country, amenities));
    }

    @PostMapping("/hotels")
    public ResponseEntity<HotelSummaryDto> saveHotel(@RequestBody SaveHotelRequestDto requestDto) {
        return ResponseEntity.ok(service.saveHotel(requestDto));
    }

    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<Void> addAmenitiesToHotel(@PathVariable Long id, @RequestBody List<String> amenities) {
        service.addAmenitiesToHotel(id, amenities);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/histogram/{param}")
    public ResponseEntity<Map<String, Integer>> getHistogram(@PathVariable String param) {
        return ResponseEntity.ok(service.getHistogram(param));
    }
}
