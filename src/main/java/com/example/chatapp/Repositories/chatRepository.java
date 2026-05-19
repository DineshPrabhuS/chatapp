package com.example.chatapp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.chatapp.Entities.chatEntity;

public interface chatRepository extends JpaRepository<chatEntity, Long> {

}
