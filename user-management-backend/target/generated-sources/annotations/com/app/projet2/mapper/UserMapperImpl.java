package com.app.projet2.mapper;

import com.app.projet2.dto.UserRequestDTO;
import com.app.projet2.dto.UserResponseDTO;
import com.app.projet2.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-02-10T12:49:34+0100",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDTO userRequestDTO) {
        if ( userRequestDTO == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.nom( userRequestDTO.getNom() );
        user.prenom( userRequestDTO.getPrenom() );
        user.email( userRequestDTO.getEmail() );
        user.login( userRequestDTO.getLogin() );
        user.isActive( userRequestDTO.getIsActive() );

        return user.build();
    }

    @Override
    public UserResponseDTO toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserResponseDTO.UserResponseDTOBuilder userResponseDTO = UserResponseDTO.builder();

        userResponseDTO.id( user.getId() );
        userResponseDTO.nom( user.getNom() );
        userResponseDTO.prenom( user.getPrenom() );
        userResponseDTO.email( user.getEmail() );
        userResponseDTO.login( user.getLogin() );
        userResponseDTO.isActive( user.getIsActive() );
        userResponseDTO.createdAt( user.getCreatedAt() );
        userResponseDTO.updatedAt( user.getUpdatedAt() );
        userResponseDTO.lastLogin( user.getLastLogin() );

        return userResponseDTO.build();
    }
}
