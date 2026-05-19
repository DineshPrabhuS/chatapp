package com.example.chatapp.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.chatapp.Entities.userEntity;
import com.example.chatapp.Repositories.userRepository;

@Service
public class userService {
    @Autowired
    private userRepository repo;

    public userEntity addUser(userEntity user) {
        return repo.save(user);
    }

    public List<userEntity> getAllUsers() {
        return repo.findAll();
    }

    public userEntity getUserById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        repo.deleteById(id);
    }

    public userEntity updateUser(Long id, userEntity updatedUser) {
        return repo.findById(id).map(user -> {
            user.setUsername(updatedUser.getUsername());
            user.setPassword(updatedUser.getPassword());
            user.setEmail(updatedUser.getEmail());
            user.setMobile(updatedUser.getMobile());
            user.setOnline(updatedUser.isOnline());
            return repo.save(user);
        }).orElse(null);
    }

    public void incrementUserMessages(Long userId) {
        repo.findById(userId).ifPresent(user -> {
            user.setTotMessages(user.getTotMessages() + 1);
            repo.save(user);
        });
    }

    public void decrementUserMessages(Long userId) {
        repo.findById(userId).ifPresent(user -> {
            user.setTotMessages(user.getTotMessages() - 1);
            repo.save(user);
        });
    }

    public void setUserOnlineStatus(Long userId, boolean online) {
        repo.findById(userId).ifPresent(user -> {
            user.setOnline(online);
            repo.save(user);
        });
    }
    
    public void addUserToGroup(Long userId, Long groupId) {
        repo.findById(userId).ifPresent(user -> {
            user.getGroupIds().add(groupId);
            repo.save(user);
        });
    }

    public void removeUserFromGroup(Long userId, Long groupId) {
        repo.findById(userId).ifPresent(user -> {
            user.getGroupIds().remove(groupId);
            repo.save(user);
        });
    }

    public List<Long> getUserGroups(Long userId) {
        return repo.findById(userId)
                   .map(user -> user.getGroupIds())
                   .orElse(null);
    }

    public boolean isUserInGroup(Long userId, Long groupId) {
        return repo.findById(userId)
                   .map(user -> user.getGroupIds().contains(groupId))
                   .orElse(false);
    }

    public List<userEntity> getUsersByGroupId(Long groupId) {
        return repo.findAll().stream()
                   .filter(user -> user.getGroupIds().contains(groupId))
                   .toList();
    }

    public void clearUserGroups(Long userId) {
        repo.findById(userId).ifPresent(user -> {
            user.getGroupIds().clear();
            repo.save(user);
        });
    }

    public void clearUserMessages(Long userId) {
        repo.findById(userId).ifPresent(user -> {
            user.setTotMessages(0L);
            repo.save(user);
        });
    }
}
