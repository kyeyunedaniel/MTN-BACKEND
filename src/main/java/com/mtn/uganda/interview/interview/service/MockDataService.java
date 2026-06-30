package com.mtn.uganda.interview.interview.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mtn.uganda.interview.interview.model.Post;
import com.mtn.uganda.interview.interview.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MockDataService {

    private final ObjectMapper objectMapper;
    private final Resource usersFile;
    private final Resource postsFile;

    private final List<User> users = new ArrayList<>();
    private final List<Post> posts = new ArrayList<>();

    public MockDataService(
            ObjectMapper objectMapper,
            @Value("${app.data.users-file}") Resource usersFile,
            @Value("${app.data.posts-file}") Resource postsFile
    ) {
        this.objectMapper = objectMapper;
        this.usersFile = usersFile;
        this.postsFile = postsFile;

        try {
            loadUsers();
            loadPosts();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<User> loadUsers() throws IOException {
        User[] usersFromFile = objectMapper.readValue(usersFile.getInputStream(), User[].class);
        users.clear();
        users.addAll(Arrays.asList(usersFromFile));
        return users;
    }

    private void loadPosts() throws IOException {
        Post[] postsFromFile = objectMapper.readValue(postsFile.getInputStream(), Post[].class);
        posts.clear();
        posts.addAll(Arrays.asList(postsFromFile));
    }

    public List<User> getUsers() {
        return users;
    }

    public User getUser(Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public Post getPost(Long id) {
        for (Post post : posts) {
            if (post.getId().equals(id)) {
                return post;
            }
        }
        return null;
    }

    public Post updatePost(Long id, Post post) {
        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId().equals(id)) {
                post.setId(id);
                Post updatedPost = post;
                posts.set(i, updatedPost);
                return updatedPost;
            }
        }
        return null;
    }

    public boolean deletePost(Long id) {
        for (int i = 0; i < posts.size(); i++) {
            if (posts.get(i).getId().equals(id)) {
                posts.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Post> getPostsByUser(Long userId) {
        List<Post> userPosts = new ArrayList<>();

        for (Post post : posts) {
            if (post.getUserId().equals(userId)) {
                userPosts.add(post);
            }
        }

        return userPosts;
    }
}
