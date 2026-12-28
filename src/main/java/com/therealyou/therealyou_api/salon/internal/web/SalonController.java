package com.therealyou.therealyou_api.salon.internal.web;

import com.therealyou.therealyou_api.salon.SalonQueries;
import com.therealyou.therealyou_api.salon.SalonDetailsDto;
import com.therealyou.therealyou_api.salon.SalonSummaryDto;
import com.therealyou.therealyou_api.salon.internal.exception.SalonNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonQueries salonQueries;

    @GetMapping("/{slug}")
    public SalonDetailsDto getSalon(@PathVariable String slug){
        return salonQueries.findActiveBySlug(slug)
                .orElseThrow(()-> new SalonNotFoundException(slug));

    }

    @GetMapping
    public PagedModel<SalonSummaryDto> searchSalons(
            @RequestParam(name = "q", required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size) {
        return new PagedModel<>(salonQueries.findSalonsByFilters(keyword, location, page, size));
    }

}
