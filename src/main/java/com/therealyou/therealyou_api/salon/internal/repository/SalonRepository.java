package com.therealyou.therealyou_api.salon.internal.repository;

import com.therealyou.therealyou_api.salon.internal.SalonStatus;
import com.therealyou.therealyou_api.salon.internal.model.Salon;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SalonRepository extends JpaRepository<Salon, UUID> {

    Optional<Salon> findBySlugAndStatus(String slug, SalonStatus status);

    /**
     * Searches active salons, ignoring case and accents.
     * An empty keyword or location disables that filter; neither may be null.
     * LOCATE is used instead of LIKE so that % and _ are plain characters.
     */
    @Query("""
            SELECT s
            FROM Salon s
            WHERE s.status = com.therealyou.therealyou_api.salon.internal.SalonStatus.ACTIVE
              AND (LOCATE(LOWER(FUNCTION('unaccent', :location)), LOWER(FUNCTION('unaccent', s.address.city))) > 0
                OR LOCATE(LOWER(FUNCTION('unaccent', :location)), LOWER(FUNCTION('unaccent', s.address.municipality))) > 0
                OR LOCATE(LOWER(FUNCTION('unaccent', :location)), LOWER(FUNCTION('unaccent', s.address.neighborhood))) > 0)
              AND (LOCATE(LOWER(FUNCTION('unaccent', :keyword)), LOWER(FUNCTION('unaccent', s.name))) > 0
                OR LOCATE(LOWER(FUNCTION('unaccent', :keyword)), LOWER(FUNCTION('unaccent', s.description))) > 0
                OR EXISTS (
                    SELECT 1
                    FROM Offering o
                    WHERE o.salon = s
                      AND o.active = true
                      AND LOCATE(LOWER(FUNCTION('unaccent', :keyword)), LOWER(FUNCTION('unaccent', o.name))) > 0))
            ORDER BY s.name, s.id
            """)
    Page<Salon> searchByFilters(@Param("keyword") String keyword,
                                @Param("location") String location, Pageable pageable);
}
