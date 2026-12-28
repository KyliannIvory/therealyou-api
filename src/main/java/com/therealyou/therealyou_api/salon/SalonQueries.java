package com.therealyou.therealyou_api.salon;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;

public interface SalonQueries {

    Optional<SalonDto> findSalon(UUID salonId);

    Optional<OfferingDto> findOffering(UUID offeringId);

    List<OfferingDto> findOfferingsBySalonId(UUID salonId);

    Optional<SalonDetailsDto> findActiveBySlug(String slug);

    Page<SalonSummaryDto> findSalonsByFilters(String keyword, String location, int page, int size);
}
