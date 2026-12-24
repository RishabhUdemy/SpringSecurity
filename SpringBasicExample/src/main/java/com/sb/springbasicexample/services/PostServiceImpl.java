package com.sb.springbasicexample.services;

import com.sb.springbasicexample.dto.PostDTO;
import com.sb.springbasicexample.entities.PostEntities;
import com.sb.springbasicexample.exception.ResourceNotFoundException;
import com.sb.springbasicexample.repository.PostRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostServiceI{

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPost() {

        return postRepository.findAll().stream().map(data->{
            PostDTO dto = new PostDTO();
            BeanUtils.copyProperties(data,dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public PostDTO createNewPost(PostDTO postDTO) {
       PostEntities entities = modelMapper.map(postDTO, PostEntities.class);
       return modelMapper.map(postRepository.save(entities),PostDTO.class);
    }

    @Override
    public PostDTO getPostById(long id) {
        PostEntities entities =  postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Resource is not available"));
        return modelMapper.map(entities,PostDTO.class);
    }
}
