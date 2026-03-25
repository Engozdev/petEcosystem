package org.engozdev.mappers;

import lombok.experimental.UtilityClass;
import org.engozdev.models.Cat;
import org.engozdev.models.CatDto;

@UtilityClass
public class CatMapper {
    public static CatDto asDto(Cat cat) {
        return CatDto.builder()
                .id(cat.getId())
                .name(cat.getName())
                .breed(cat.getBreed().name())
                .color(cat.getColor().name())
                .birthDate(cat.getBirthDate())
                .ownerId(cat.getOwnerId())
                .build();
    }
}
