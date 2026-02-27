package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/likes")
public class LikeController {

    @Autowired
    private LikeRepository likeRepository;

    @GetMapping("/blog/{blogId}/count")
    public ResponseEntity<?> getLikeCount(@PathVariable Long blogId) {
        long count = likeRepository.countByBlogId(blogId);
        return ResponseEntity.ok(Map.of("count", count));
    }

    @GetMapping("/blog/{blogId}/user/{userId}")
    public ResponseEntity<?> hasLiked(@PathVariable Long blogId, @PathVariable Long userId) {
        boolean liked = likeRepository.findByBlogIdAndUserId(blogId, userId).isPresent();
        return ResponseEntity.ok(Map.of("liked", liked));
    }

    @PostMapping
    public ResponseEntity<?> toggleLike(@RequestBody Like like) {
        return likeRepository.findByBlogIdAndUserId(like.getBlogId(), like.getUserId())
            .map(existing -> {
                likeRepository.delete(existing);
                long count = likeRepository.countByBlogId(like.getBlogId());
                return ResponseEntity.ok(Map.of("liked", false, "count", count));
            })
            .orElseGet(() -> {
                likeRepository.save(like);
                long count = likeRepository.countByBlogId(like.getBlogId());
                return ResponseEntity.ok(Map.of("liked", true, "count", count));
            });
    }
}
