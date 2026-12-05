package com.vbs.demo.repositories;

import com.vbs.demo.models.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository< User ,Integer>  {
    User findByUsername(String username);

    List<User> id(int id);

    User findByEmail(String attr0);

    List<User> findAllByRole(String customer, Sort sort);

    List<User> findAllByUsernameContainingIgnoreCaseAndRole(String keyword, String customer);
}