package org.engozdev.security.mappers;

import lombok.experimental.UtilityClass;
import org.engozdev.security.models.UserDto;
import org.engozdev.security.models.User;

@UtilityClass
public class UserMapper {
    public static UserDto asDto(User user) {
        return UserDto.builder()
                .name(user.getName())
                .id(user.getId())
                .ownerId(user.getOwnerId())
                .password(user.getPassword())
                .role(user.getRole().name())
                .build();
    }
}
