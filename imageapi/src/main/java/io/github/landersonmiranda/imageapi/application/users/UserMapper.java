package io.github.landersonmiranda.imageapi.application.users;


import io.github.landersonmiranda.imageapi.api.dto.UserDTO;
import io.github.landersonmiranda.imageapi.domain.entities.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User mapToUser(UserDTO dto){
        return User.builder()
                .email(dto.getEmail())
                .name(dto.getName())
                .password(dto.getPassword())
                .build();
    }

}
