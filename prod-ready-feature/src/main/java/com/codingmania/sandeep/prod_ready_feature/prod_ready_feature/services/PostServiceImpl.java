package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.services;

import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.dto.PostDTO;
import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.entities.PostEntity;
import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.exception.ResourcceNotFoundException;
import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class PostServiceImpl  implements  PostServcie{

private final PostRepository postRepository;
private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(postEntity -> modelMapper
                .map(postEntity,PostDTO.class))
                .collect(Collectors.toList());

    }

    @Override
    public PostDTO createNewPost(PostDTO inputPost) {
        PostEntity postEntity = modelMapper.map(inputPost, PostEntity.class);

        return modelMapper.map(postRepository.save(postEntity), PostDTO.class);
    }

    @Override
    public PostDTO getPostById(Long postId) {
        PostEntity getEntity = postRepository.findById(postId)
                .orElseThrow(() -> new ResourcceNotFoundException("Post not found with id " + postId));
        return modelMapper.map(getEntity, PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO inputPost, Long postId) {
        inputPost.setId(postId);
        PostEntity geOldtEntity = postRepository.findById(postId)
                .orElseThrow(() -> new ResourcceNotFoundException("Post not found with id " + postId));
        modelMapper.map(inputPost, PostEntity.class);
        modelMapper.map(inputPost,geOldtEntity);
        postRepository.save(geOldtEntity);
        return modelMapper.map(geOldtEntity, PostDTO.class);

    }
}
