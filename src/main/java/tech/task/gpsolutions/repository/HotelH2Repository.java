package tech.task.gpsolutions.repository;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.task.gpsolutions.entity.HotelEntity;

import java.util.List;

@Repository
public interface HotelH2Repository extends JpaRepository<HotelEntity, Long> {

    @NullMarked
    List<HotelEntity> findAll();

    HotelEntity findHotelEntityById(Long id);
}
