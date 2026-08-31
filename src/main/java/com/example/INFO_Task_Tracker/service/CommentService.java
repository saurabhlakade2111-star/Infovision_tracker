package com.example.INFO_Task_Tracker.service;

import com.example.INFO_Task_Tracker.dto.CommentResponse;
import com.example.INFO_Task_Tracker.dto.CreateCommentRequest;

import java.util.List;

public interface CommentService {

    CommentResponse addComment(
            Long issueId,
            CreateCommentRequest request
    );

    List<CommentResponse> getComments(Long issueId);

    void deleteComment(Long issueId, Long commentId);
}