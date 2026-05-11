package com.example.Exercise.Repository.Repository;

import com.example.Exercise.Repository.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);


    @Query("select u from User u where u.username=?1 And u.password =?2 ")
    User findUserByUsernameAndPassword(String username, String password);

    User findUserByEmail(String email);

    List<User> findUserByRole(String role);

    @Query("select u from User u where u.age>=?1 ")
    List<User> giveUserBasedAge( Integer age);

}
