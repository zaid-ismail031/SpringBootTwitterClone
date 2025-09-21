package com.zaidismail.twitterclone.controller;

import com.zaidismail.twitterclone.repository.PostRepository;
import com.zaidismail.twitterclone.model.Post;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PostController.class)
public class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean  // Use @MockitoBean instead of deprecated @MockBean
    private PostRepository postRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllPosts() throws Exception {
        Post post = new Post();
        post.setId(1L);
        post.setAuthor("Alice");
        post.setContent("Hello World");

        when(postRepository.findAll()).thenReturn(List.of(post));

        mockMvc.perform(get("/api/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].author").value("Alice"))
                .andExpect(jsonPath("$[0].content").value("Hello World"));
    }

    @Test
    void testCreatePost() throws Exception {
        Post post = new Post();
        post.setAuthor("Bob");
        post.setContent("New Post");

        Post savedPost = new Post();
        savedPost.setId(1L);
        savedPost.setAuthor("Bob");
        savedPost.setContent("New Post");

        when(postRepository.save(any(Post.class))).thenReturn(savedPost);

        mockMvc.perform(post("/api/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(post)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.author").value("Bob"))
                .andExpect(jsonPath("$.content").value("New Post"));
    }
}