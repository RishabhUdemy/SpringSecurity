package com.sb.springbasicexample.controller;

import com.sb.springbasicexample.dto.PostDTO;
import com.sb.springbasicexample.services.PostServiceI;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/post")
public class PostController {

    private final PostServiceI postService;

    @GetMapping
    public List<PostDTO> getAllPost() {
        return postService.getAllPost();
    }

    @GetMapping("/{postId}")
    public PostDTO getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }

    @PostMapping
    public PostDTO createNewPost(@RequestBody PostDTO postDTO) {
        return postService.createNewPost(postDTO);
    }


}
