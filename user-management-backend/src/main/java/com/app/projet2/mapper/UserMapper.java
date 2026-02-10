package com.app.projet2.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.app.projet2.dto.UserRequestDTO;
import com.app.projet2.dto.UserResponseDTO;
import com.app.projet2.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "lastLogin", ignore = true)
    @Mapping(target = "password", ignore = true)
    User toEntity(UserRequestDTO userRequestDTO);
    
    UserResponseDTO toDto(User user);
}
