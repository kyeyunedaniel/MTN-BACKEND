package com.mtn.uganda.interview.interview.controller;

import com.mtn.uganda.interview.interview.model.Post;
import com.mtn.uganda.interview.interview.model.User;
import com.mtn.uganda.interview.interview.service.MockDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MockDataController {

    private final MockDataService mockDataService;

    public MockDataController(MockDataService mockDataService) {
        this.mockDataService = mockDataService;
    }

    @GetMapping("/post-list")
    public List<Post> getPosts() {
        return mockDataService.getPosts();
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<?> getPost(@PathVariable Long id) {
        Post post = mockDataService.getPost(id);

        if (post == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(post);
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Long id, @RequestBody Post post) {
        Post updatedPost = mockDataService.updatePost(id, post);

        if (updatedPost == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id) {
        boolean deleted = mockDataService.deletePost(id);

        if (deleted) {
            return ResponseEntity.ok("Post deleted");
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/posts/user/{user_id}")
    public List<Post> getPostsByUser(@PathVariable Long user_id) {
        return mockDataService.getPostsByUser(user_id);
    }

    @GetMapping("/user")
    public List<User> getUsers() {
        return mockDataService.getUsers();
    }

    @GetMapping("/users/load")
    public List<User> loadUsers() throws Exception {
        return mockDataService.loadUsers();
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        User user = mockDataService.getUser(id);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }
}
