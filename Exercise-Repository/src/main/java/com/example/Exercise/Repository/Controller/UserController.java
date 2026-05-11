package com.example.Exercise.Repository.Controller;

import com.example.Exercise.Repository.Api.ApiResponse;
import com.example.Exercise.Repository.Model.User;
import com.example.Exercise.Repository.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUser() {
        return ResponseEntity.status(200).body(userService.getAllUser());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(201).body(new ApiResponse("user added successfully "));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully "));

    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.status(200).body(userService.getUserByEmail(email));
    }


    @GetMapping("role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userService.getUserByRole(role));
    }

    @GetMapping("age/{age}")
    public ResponseEntity<?> giveUserBasedAge(@PathVariable Integer age){
        return ResponseEntity.status(200).body(userService.giveUserBasedAge(age));
    }

    @GetMapping("check/{username}/{password}")
    public ResponseEntity<?> checkUsernameAndPassword(@PathVariable String username,@PathVariable String password){
       userService.checkUsernameAndPassword(username,password);
        return ResponseEntity.status(200).body("correct username and password");}

}
