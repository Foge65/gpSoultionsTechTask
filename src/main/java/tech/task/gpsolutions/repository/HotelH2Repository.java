package tech.task.gpsolutions.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tech.task.gpsolutions.entity.HotelEntity;

import java.util.List;

@Repository
public interface HotelH2Repository extends JpaRepository<HotelEntity, Long> {

    @Query("SELECT DISTINCT h FROM HotelEntity h " +
            "JOIN h.amenities a " +
            "WHERE (:name IS NULL OR :name = '' OR LOWER(h.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
            "AND (:brand IS NULL OR :brand = '' OR LOWER(h.brand) = LOWER(:brand)) " +
            "AND (:city IS NULL OR :city = '' OR LOWER(h.address.city) = LOWER(:city)) " +
            "AND (:country IS NULL OR :country = '' OR LOWER(h.address.country) = LOWER(:country)) " +
            "AND (:amenities IS NULL OR :amenities = '' OR a IN (:amenities))")
    List<HotelEntity> searchHotels(
            @Param("name") String name,
            @Param("brand") String brand,
            @Param("city") String city,
            @Param("country") String country,
            @Param("amenities") List<String> amenities
    );

    @Query("SELECT h.brand, COUNT(h) FROM HotelEntity h GROUP BY h.brand")
    List<Object[]> countByBrand();

    @Query("SELECT h.address.city, COUNT(h) FROM HotelEntity h GROUP BY h.address.city")
    List<Object[]> countByCity();

    @Query("SELECT h.address.country, COUNT(h) FROM HotelEntity h GROUP BY h.address.country")
    List<Object[]> countByCountry();

    @Query("SELECT a, COUNT(h) FROM HotelEntity h JOIN h.amenities a GROUP BY a")
    List<Object[]> countByAmenities();
}
