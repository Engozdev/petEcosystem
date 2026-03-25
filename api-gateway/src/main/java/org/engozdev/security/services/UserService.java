package org.engozdev.security.services;

import org.engozdev.security.models.UserDto;

public interface UserService {
    UserDto CreateUser(UserDto userDto);
    UserDto getUserByName(String name);
    UserDto getCurrentUser();
}
