package com.example.INFO_Task_Tracker.dto;

import com.example.INFO_Task_Tracker.entity.Comment;

import java.time.LocalDateTime;

public class CommentResponse {

    private Long id;
    private Long issueId;
    private String content;
    private LocalDateTime createdAt;

    public CommentResponse(
            Long id,
            Long issueId,
            String content,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.issueId = issueId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public static CommentResponse from(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getIssueId(),
                comment.getContent(),
                comment.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public Long getIssueId() {
        return issueId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}