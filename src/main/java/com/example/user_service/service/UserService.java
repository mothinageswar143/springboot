package com.example.user_service.service;



import com.example.user_service.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto getUserByEmail(String email);
    UserDto createUser(UserDto userDto);
    UserDto updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
    UserDto activateUser(Long id);
    UserDto deactivateUser(Long id);
    boolean existsById(Long id);
    boolean existsByEmail(String email);
    long countUsers();
    List<UserDto> getActiveUsers();
    List<UserDto> searchUsersByName(String name);
}
