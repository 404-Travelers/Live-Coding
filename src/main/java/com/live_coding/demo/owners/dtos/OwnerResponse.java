package com.live_coding.demo.owners.dtos;

import com.live_coding.demo.houses.dtos.HouseResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record OwnerResponse(
        Integer id,
        String name,
        String surname,
        String email,
        List<HouseResponse> houses
) {
}
