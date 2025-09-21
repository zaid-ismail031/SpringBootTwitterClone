package com.zaidismail.twitterclone.repository;

import com.zaidismail.twitterclone.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}
