package com.example.chatapp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.chatapp.Entities.messageEntity;

public interface messageRepository extends JpaRepository<messageEntity, Long> {

}
