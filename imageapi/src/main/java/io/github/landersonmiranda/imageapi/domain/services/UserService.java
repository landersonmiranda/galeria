package io.github.landersonmiranda.imageapi.domain.services;

import io.github.landersonmiranda.imageapi.domain.AccessToken;
import io.github.landersonmiranda.imageapi.domain.entities.User;

public interface UserService {
    User getByEmail(String email);
    User save(User user);

    AccessToken authenticate(String email, String password);



}
