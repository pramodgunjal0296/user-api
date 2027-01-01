package com.pramod.user_api.mappers;

import com.pramod.user_api.dtos.RegisterUserRequest;
import com.pramod.user_api.dtos.UpdateUserRequest;
import com.pramod.user_api.dtos.UserDto;
import com.pramod.user_api.entities.User;
import org.mapstruct.MappingTarget;

public interface UserMapper {
     UserDto toDto(User user);
     User toEntity(RegisterUserRequest request);
     void update(UpdateUserRequest request, @MappingTarget User user);
}

