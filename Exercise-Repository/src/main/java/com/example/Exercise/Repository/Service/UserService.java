package com.example.Exercise.Repository.Service;

import com.example.Exercise.Repository.Api.ApiException;
import com.example.Exercise.Repository.Model.User;
import com.example.Exercise.Repository.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer id , User user){
        User oldUser = userRepository.findUserById(id);
        if(oldUser == null){
            throw new ApiException("user not found");
        }
        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());
        userRepository.save(oldUser);
    }
    public void deleteUser(Integer id ){
        User oldUser = userRepository.findUserById(id);
        if(oldUser == null){
            throw new ApiException("user not found");
        }
        userRepository.delete(oldUser);
    }


    public void checkUsernameAndPassword(String username, String password ){
        if(userRepository.findUserByUsernameAndPassword(username,password) == null){
            throw new ApiException("incorrect username or password");

        }
    }

    public User getUserByEmail(String email){
        User user = userRepository.findUserByEmail(email);
        if (user == null) {
            throw new ApiException("not found user");
        }
        return user;
    }


    public List<User> getUserByRole(String role) {

        List<User> userList = userRepository.findUserByRole(role);
        if (userList.isEmpty()) {
            throw new ApiException("not found user with this role "+role);
        }

        return userList;
    }


    public List<User> giveUserBasedAge(Integer age){
        List<User> userList = userRepository.giveUserBasedAge(age);
        if (userList.isEmpty()) {
            throw new ApiException("not found user");
        }
        return userList;
    }


}
