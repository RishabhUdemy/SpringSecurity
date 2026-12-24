package com.sb.springbasicexample.services;

import com.sb.springbasicexample.dto.PostDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PostServiceI {

    List<PostDTO> getAllPost();
    PostDTO createNewPost(PostDTO postDTO);

    PostDTO getPostById(long id);
}
