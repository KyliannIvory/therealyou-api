package com.therealyou.therealyou_api.salon.internal.mapper;

import com.therealyou.therealyou_api.salon.AddressDto;
import com.therealyou.therealyou_api.salon.SalonDto;
import com.therealyou.therealyou_api.salon.SalonDetailsDto;
import com.therealyou.therealyou_api.salon.SalonSummaryDto;
import com.therealyou.therealyou_api.salon.internal.model.Address;
import com.therealyou.therealyou_api.salon.internal.model.Offering;
import com.therealyou.therealyou_api.salon.internal.model.Salon;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(uses = OfferingMapper.class)
public interface SalonMapper {

    SalonDto toDto(Salon salon);
    AddressDto toDto(Address address);
    SalonDetailsDto toDetailsDto(Salon salon, List<Offering> offerings);
    SalonSummaryDto toSummaryDto(Salon salon);
}
