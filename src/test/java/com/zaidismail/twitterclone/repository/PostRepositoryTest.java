package com.zaidismail.twitterclone.repository;

import com.zaidismail.twitterclone.model.Post;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class PostRepositoryTest {

    @Autowired
    private PostRepository postRepository;

    @Test
    void testSaveAndFindPost() {
        // given
        Post post = new Post();
        post.setAuthor("Alice");
        post.setContent("Hello World");

        // when
        Post savedPost = postRepository.save(post);
        List<Post> posts = postRepository.findAll();

        // then
        assertThat(savedPost.getId()).isNotNull();
        assertThat(posts).hasSize(1);
        assertThat(posts.get(0).getAuthor()).isEqualTo("Alice");
    }
}