package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/blog/{blogId}")
    public List<Comment> getCommentsByBlog(@PathVariable Long blogId) {
        return commentRepository.findByBlogId(blogId);
    }

    @PostMapping
    public ResponseEntity<?> addComment(@RequestBody Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        // fetch username to store with comment
        userRepository.findById(comment.getUserId()).ifPresent(user ->
            comment.setUsername(user.getUsername())
        );
        Comment saved = commentRepository.save(comment);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id, @RequestParam Long userId) {
        return commentRepository.findById(id).map(comment -> {
            if (!comment.getUserId().equals(userId)) {
                return ResponseEntity.status(403).body(Map.of("error", "Not authorized"));
            }
            commentRepository.delete(comment);
            return ResponseEntity.ok(Map.of("success", true));
        }).orElse(ResponseEntity.notFound().build());
    }
}
