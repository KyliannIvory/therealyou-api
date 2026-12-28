package com.therealyou.therealyou_api.salon.internal.service;

import com.therealyou.therealyou_api.salon.SalonDto;
import com.therealyou.therealyou_api.salon.SalonDetailsDto;
import com.therealyou.therealyou_api.salon.SalonSummaryDto;
import com.therealyou.therealyou_api.salon.internal.SalonStatus;
import com.therealyou.therealyou_api.salon.internal.mapper.SalonMapper;
import com.therealyou.therealyou_api.salon.internal.repository.SalonRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class SalonService {

    private static final int MAX_PAGE_SIZE = 15;

    private final SalonRepository repo;
    private final SalonMapper mapper;
    private final OfferingService offeringService;

    public Optional<SalonDto> findById(UUID salonId) {
        return repo
                .findById(salonId)
                .map(mapper::toDto);
    }

    public Optional<SalonDetailsDto> findActiveBySlug(String slug) {
        return repo
                .findBySlugAndStatus(slug, SalonStatus.ACTIVE)
                .map(salon -> mapper.toDetailsDto(
                        salon, offeringService.findActiveBySalonId(salon.getId())));
    }

    public Page<SalonSummaryDto> findSalonsByFilters(
            String keyword,
            String location,
            int page,
            int size) {

        int safeSize = Math.clamp(size, 1, MAX_PAGE_SIZE);
        int safePage = Math.clamp(page, 0, Integer.MAX_VALUE / safeSize);

        return repo
                .searchByFilters(
                        emptyIfNull(keyword),
                        emptyIfNull(location),
                        PageRequest.of(safePage, safeSize))
                .map(mapper::toSummaryDto);
    }

    private static String emptyIfNull(String filter) {
        return filter == null ? "" : filter.strip();
    }

}
