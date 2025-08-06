package com.live_coding.demo.owners.dtos;

import com.live_coding.demo.houses.dtos.HouseResponse;
import com.live_coding.demo.houses.dtos.HouseMapper;
import com.live_coding.demo.owners.Owner;

import java.util.List;

public class OwnerMapper {
    public static Owner toEntity (OwnerRequest ownerRequest){
        return Owner.builder()
                .name(ownerRequest.name())
                .surname(ownerRequest.surname())
                .email(ownerRequest.email())
                .build();
    }
    public static OwnerResponse toDto (Owner owner){
        List<HouseResponse> housesDto = owner.getHouses()
                .stream()
                .map(HouseMapper::toDto)
                .toList();
        return OwnerResponse.builder()
                .id(owner.getId())
                .name(owner.getName())
                .surname(owner.getSurname())
                .email(owner.getEmail())
                .houses(housesDto)
                .build();

    }
}
