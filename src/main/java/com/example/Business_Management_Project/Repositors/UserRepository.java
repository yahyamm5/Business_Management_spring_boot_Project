package com.example.Business_Management_Project.Repositors;

import com.example.Business_Management_Project.moduls.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

}
