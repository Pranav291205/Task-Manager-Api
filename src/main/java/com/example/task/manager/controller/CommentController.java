package com.example.task.manager.controller;

import com.example.task.manager.dto.comment.CreateCommentRequest;
import com.example.task.manager.entity.Comment;
import com.example.task.manager.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public ResponseEntity<Comment> createComment(
            @Valid @RequestBody CreateCommentRequest request) {

        // Temporary user ID.
        // Later this will come from the authenticated JWT user.
        Long userId = 1L;

        return ResponseEntity.ok(
                commentService.createComment(request, userId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getComment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                commentService.getCommentById(id)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long id) {

        commentService.deleteComment(id);

        return ResponseEntity.ok("Comment deleted successfully");
    }
}