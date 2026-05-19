package com.example.chatapp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.chatapp.Entities.userEntity;

public interface userRepository extends JpaRepository<userEntity, Long> {

}
