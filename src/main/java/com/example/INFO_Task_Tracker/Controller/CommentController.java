package com.example.INFO_Task_Tracker.Controller;

import com.example.INFO_Task_Tracker.dto.CommentResponse;
import com.example.INFO_Task_Tracker.dto.CreateCommentRequest;
import com.example.INFO_Task_Tracker.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(
        origins = "http://localhost:5173",
        methods = {
                RequestMethod.GET,
                RequestMethod.POST,
                RequestMethod.PUT,
                RequestMethod.DELETE,
                RequestMethod.OPTIONS
        }
)
@RestController
@RequestMapping("/api/issues/{issueId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse addComment(
            @PathVariable Long issueId,
            @Valid @RequestBody CreateCommentRequest request
    ) {
        return commentService.addComment(issueId, request);
    }

    @GetMapping
    public List<CommentResponse> getComments(
            @PathVariable Long issueId
    ) {
        return commentService.getComments(issueId);
    }

    @DeleteMapping("/{commentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(
            @PathVariable Long issueId,
            @PathVariable Long commentId
    ) {
        commentService.deleteComment(issueId, commentId);
    }
}