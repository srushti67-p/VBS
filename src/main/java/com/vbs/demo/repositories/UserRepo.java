package com.vbs.demo.repositories;

import com.vbs.demo.models.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Declared As Repository
public interface UserRepo extends JpaRepository<User,Integer> // requires table name and Primary key's Datatype
{

    User findByUsername(Object username);

    User findByEmail(String value);

    List<User> findAllByRole(String role);

    Object findAllByUsernameContainingIgnoreCaseAndRole(String keyword, String customer);

    List<User> findAllByRole(String customer, Sort sort);
}