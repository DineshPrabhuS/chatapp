package com.example.chatapp.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.chatapp.Entities.groupEntity;
import com.example.chatapp.Repositories.groupRepository;

@Service
public class groupService {
    @Autowired

    private groupRepository repo;

    public groupEntity addGroup(groupEntity group) {
        return repo.save(group);
    }

    public List<groupEntity> getAllGroups() {
        return repo.findAll();
    }

    public groupEntity getGroupById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteGroup(Long id) {
        repo.deleteById(id);
    }

    public groupEntity updateGroup(Long id, groupEntity updatedGroup) {
        return repo.findById(id).map(group -> {
            group.setGroup_name(updatedGroup.getGroup_name());
            group.setTotMessages(updatedGroup.getTotMessages());
            group.setMemberIds(updatedGroup.getMemberIds());
            return repo.save(group);
        }).orElse(null);
    }

    public void addMemberToGroup(Long groupId, Long userId) {
        repo.findById(groupId).ifPresent(group -> {
            group.getMemberIds().add(userId);
            repo.save(group);
        });
    }

    public void removeMemberFromGroup(Long groupId, Long userId) {
        repo.findById(groupId).ifPresent(group -> {
            group.getMemberIds().remove(userId);
            repo.save(group);
        });
    }

    public void incrementGroupMessages(Long groupId) {
        repo.findById(groupId).ifPresent(group -> {
            group.setTotMessages(group.getTotMessages() + 1);
            repo.save(group);
        });
    }

    public void decrementGroupMessages(Long groupId) {
        repo.findById(groupId).ifPresent(group -> {
            group.setTotMessages(group.getTotMessages() - 1);
            repo.save(group);
        });
    }

    public boolean isUserInGroup(Long groupId, Long userId) {
        return repo.findById(groupId)
                   .map(group -> group.getMemberIds().contains(userId))
                   .orElse(false);
    }

    public List<Long> getGroupMembers(Long groupId) {
        return repo.findById(groupId)
                   .map(group -> group.getMemberIds())
                   .orElse(null);
    }

    public List<groupEntity> getGroupsForUser(Long userId) {
        return repo.findAll().stream()
                   .filter(group -> group.getMemberIds().contains(userId))
                   .toList();
    }

    public void clearGroupMessages(Long groupId) {
        repo.findById(groupId).ifPresent(group -> {
            group.setTotMessages(0L);
            repo.save(group);
        });
    }

    public void clearGroupMembers(Long groupId) {
        repo.findById(groupId).ifPresent(group -> {
            group.getMemberIds().clear();
            repo.save(group);
        });
    }
}
