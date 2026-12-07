package com.therealyou.therealyou_api.salon;

import java.util.List;
import java.util.UUID;

public record SalonDetailsDto(
        UUID id,
        String slug,
        String name,
        String description,
        String phone,
        AddressDto address,
        List<OfferingDto> offerings
) {}
