package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.controllers;

import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.dto.PostDTO;
import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.services.PostServcie;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path ="/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostServcie postService;

    @GetMapping()
    public List<PostDTO> getAllPosts(){
       return postService.getAllPosts();
    }

    @PostMapping
    public PostDTO createNewPostg(@RequestBody PostDTO inputpost){

        return postService.createNewPost(inputpost);
    }

    @GetMapping("/{postId}")
    public PostDTO getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }


    @PutMapping("{postId}")
    public PostDTO updatePost(@RequestBody PostDTO inputPost,@PathVariable Long postId ) {
        return postService.updatePost(inputPost, postId);

    }
}
