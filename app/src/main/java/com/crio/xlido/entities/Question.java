package com.crio.xlido.entities;

import java.time.LocalDateTime;
import java.util.*;

public class Question {
    private final Long id;
    private final String content;
    private final Long organizerId;
    private final Long eventId;
    private final LocalDateTime createdAt = LocalDateTime.now();
    

    private Set<Long> upvotedByUsers = new HashSet<>();
    private List<String> replies = new ArrayList<>();

    
    public Question(Long id, String content, Long organizerId, Long eventId) {
        this.id = id;
        this.content = content;
        this.organizerId = organizerId;
        this.eventId = eventId;
       
    }
    public Long getId() {
        return id;
    }
    public String getContent() {
        return content;
    }
    public Long getOrganizerId() {
        return organizerId;
    }
    public Long getEventId() {
        return eventId;
    }

    public boolean hasUserUpvoted(Long organizerId) {
        return upvotedByUsers.contains(organizerId);
    }

    public void upvote(Long organizerId) {
        upvotedByUsers.add(organizerId);
    }

    public void addReply(Long userId, String reply) {
        replies.add("User " + userId + ": " + reply);
    }
    
    public Set<Long> getUpvotedByUsers() {
        return upvotedByUsers;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<String> getReplies() {
        return replies;
    }


    @Override
    public String toString() {
        return "Question [content=" + content + ", createdAt=" + createdAt + ", eventId=" + eventId
                + ", id=" + id + ", organizerId=" + organizerId + ", replies=" + replies
                + ", upvotedByUsers=" + upvotedByUsers + "]";
    }
 
}