package com.example.INFO_Task_Tracker.service;

import com.example.INFO_Task_Tracker.dto.CommentResponse;
import com.example.INFO_Task_Tracker.dto.CreateCommentRequest;
import com.example.INFO_Task_Tracker.entity.Comment;
import com.example.INFO_Task_Tracker.Repository.CommentRepository;
import com.example.INFO_Task_Tracker.Repository.IssueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final IssueRepository issueRepository;

    public CommentServiceImpl(
            CommentRepository commentRepository,
            IssueRepository issueRepository
    ) {
        this.commentRepository = commentRepository;
        this.issueRepository = issueRepository;
    }

    @Override
    public CommentResponse addComment(
            Long issueId,
            CreateCommentRequest request
    ) {

        issueRepository.findById(issueId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Issue not found: " + issueId
                        )
                );

        Comment comment = new Comment();

        comment.setIssueId(issueId);
        comment.setContent(request.getContent());

        Comment savedComment = commentRepository.save(comment);

        return CommentResponse.from(savedComment);
    }

    @Override
    public List<CommentResponse> getComments(Long issueId) {

        issueRepository.findById(issueId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Issue not found: " + issueId
                        )
                );

        return commentRepository
                .findByIssueIdOrderByCreatedAtAsc(issueId)
                .stream()
                .map(CommentResponse::from)
                .toList();
    }

    @Override
    public void deleteComment(
            Long issueId,
            Long commentId
    ) {

        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Comment not found: " + commentId
                        )
                );

        if (!comment.getIssueId().equals(issueId)) {
            throw new RuntimeException(
                    "Comment does not belong to this issue"
            );
        }

        commentRepository.delete(comment);
    }
}