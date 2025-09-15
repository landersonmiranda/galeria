package io.github.landersonmiranda.imageapi.api.controllers;


import io.github.landersonmiranda.imageapi.api.dto.AuthDTO;
import io.github.landersonmiranda.imageapi.api.dto.UserDTO;
import io.github.landersonmiranda.imageapi.application.users.UserMapper;
import io.github.landersonmiranda.imageapi.domain.entities.User;
import io.github.landersonmiranda.imageapi.domain.exceptions.DuplicatedTupleException;
import io.github.landersonmiranda.imageapi.domain.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.DuplicateFormatFlagsException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public ResponseEntity save(@RequestBody UserDTO dto){
        try {
            User user = userMapper.mapToUser(dto);
            userService.save(user);

            return ResponseEntity.status(HttpStatus.CREATED).build();
        }catch (DuplicatedTupleException e){
            Map<String, String > jsonResult = Map.of("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(jsonResult);
        }

    }

    @PostMapping("/auth")
    public ResponseEntity authenticate(@RequestBody AuthDTO dto){
        var token = userService.authenticate(dto.getEmail(), dto.getPassword());
        if(token == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(token);
    }

  /*
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }


    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable UUID id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable UUID id, @RequestBody UpdateUserDTO dto) throws Exception{
        return new ResponseEntity<UserDTO>(userService.update(id, dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UserDTO> deleteUser(@PathVariable UUID id){
        try{
            UserDTO user = userService.remove(id);
            return new ResponseEntity<UserDTO>(user, HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<UserDTO>(HttpStatus.NOT_FOUND);
        }
    }


     */

}
