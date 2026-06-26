package com.example.landmarketplace.repository;

import com.example.landmarketplace.entity.Land;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LandRepo extends JpaRepository<Land, Long> {


    @Query("SELECT l FROM Land l WHERE " +
            "(:location IS NULL OR LOWER(l.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
            "(:landType IS NULL OR LOWER(l.landType) = LOWER(:landType)) AND " +
            "(:status IS NULL OR LOWER(l.status) = LOWER(:status))")
    Page<Land> searchLands(@Param("location") String location,
                           @Param("landType") String landType,
                           @Param("status") String status,
                           Pageable pageable);


    List<Land> findByTitleContainingIgnoreCase(String title);
}
