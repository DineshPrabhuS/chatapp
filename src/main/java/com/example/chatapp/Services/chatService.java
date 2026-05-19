package com.example.chatapp.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.chatapp.Repositories.chatRepository;

@Service
public class chatService {
    @Autowired

    private chatRepository repo;
    
}
