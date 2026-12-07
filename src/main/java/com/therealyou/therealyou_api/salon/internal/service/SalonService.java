package com.therealyou.therealyou_api.salon.internal.service;

import com.therealyou.therealyou_api.salon.SalonDto;
import com.therealyou.therealyou_api.salon.SalonDetailsDto;
import com.therealyou.therealyou_api.salon.internal.SalonStatus;
import com.therealyou.therealyou_api.salon.internal.mapper.SalonMapper;
import com.therealyou.therealyou_api.salon.internal.repository.SalonRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class SalonService {

    private final SalonRepository repo;
    private final SalonMapper mapper;
    private final OfferingService offeringService;

    public Optional<SalonDto> findById(UUID salonId) {
        return repo.findById(salonId).map(mapper::toDto);
    }

    public Optional<SalonDetailsDto> findActiveBySlug(String slug){
        return repo.findBySlugAndStatus(slug, SalonStatus.ACTIVE)
                .map(salon -> mapper.toDetailsDto(
                        salon, offeringService.findActiveBySalonId(salon.getId())));
    }

}
