package com.therealyou.therealyou_api.salon;

public record SalonSummaryDto(
        String name,
        String description,
        AddressDto address,
        String slug
) {
}
