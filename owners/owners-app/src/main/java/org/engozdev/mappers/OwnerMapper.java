package org.engozdev.mappers;

import lombok.experimental.UtilityClass;
import org.engozdev.models.OwnerDto;
import org.engozdev.models.Owner;

@UtilityClass
public class OwnerMapper {
    public static OwnerDto asDto(Owner owner) {
        return OwnerDto.builder()
                .id(owner.getId())
                .name(owner.getName())
                .birthDate(owner.getBirthDate())
                .build();
    }
}
