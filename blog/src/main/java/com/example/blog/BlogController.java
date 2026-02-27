package com.example.blog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private LikeRepository likeRepository;

    // Public feed - all blogs for everyone to see
    @GetMapping
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBlog(@PathVariable Long id) {
        return blogRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createBlog(@RequestBody Blog blog) {
        blog.setCreatedAt(LocalDateTime.now());
        blog.setUpdatedAt(LocalDateTime.now());
        Blog savedBlog = blogRepository.save(blog);
        return ResponseEntity.ok(savedBlog);
    }

    // Only owner can update
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBlog(@PathVariable Long id, @RequestBody Blog blog) {
        return blogRepository.findById(id)
                .map(existingBlog -> {
                    if (!existingBlog.getUserId().equals(blog.getUserId())) {
                        return ResponseEntity.status(403).body(Map.of("error", "Not authorized"));
                    }
                    existingBlog.setTitle(blog.getTitle());
                    existingBlog.setContent(blog.getContent());
                    existingBlog.setUpdatedAt(LocalDateTime.now());
                    return ResponseEntity.ok(blogRepository.save(existingBlog));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Only owner can delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBlog(@PathVariable Long id, @RequestParam Long userId) {
        return blogRepository.findById(id)
                .map(blog -> {
                    if (!blog.getUserId().equals(userId)) {
                        return ResponseEntity.status(403).body(Map.of("error", "Not authorized"));
                    }
                    commentRepository.deleteByBlogId(id);
                    likeRepository.deleteByBlogId(id);
                    blogRepository.delete(blog);
                    return ResponseEntity.ok(Map.of("success", true));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<Blog> searchBlogs(@RequestParam String keyword) {
        return blogRepository.searchBlogs(keyword);
    }

    @GetMapping("/user/{userId}")
    public List<Blog> getBlogsByUser(@PathVariable Long userId) {
        return blogRepository.findByUserId(userId);
    }
}