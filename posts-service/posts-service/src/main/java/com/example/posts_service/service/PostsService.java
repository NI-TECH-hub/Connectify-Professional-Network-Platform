package com.example.posts_service.service;

import com.example.posts_service.auth.UserContextHolder;
import com.example.posts_service.client.ConnectionsClient;
import com.example.posts_service.dto.PersonDTO;
import com.example.posts_service.dto.PostCreateRequestDTO;
import com.example.posts_service.dto.PostDTO;
import com.example.posts_service.entity.Post;
import com.example.posts_service.exceptions.ResourceNotFoundException;
import com.example.posts_service.repository.PostsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostsService {

    private final PostsRepository postsRepository;
    private final ModelMapper modelMapper;
    private final ConnectionsClient connectionsClient;

    public PostDTO createPost(PostCreateRequestDTO postDTO, Long userId) {
        Post post = modelMapper.map(postDTO,Post.class);
        post.setUserId(userId);

        Post savedPost = postsRepository.save(post);
        return modelMapper.map(savedPost,PostDTO.class);
    }

    public PostDTO getPostById(Long postId) {
        log.debug("Getting post with id {}", postId);

        Long userId = UserContextHolder.getCurrentUserId();

        List<PersonDTO> firstConnections = connectionsClient.getFirstConnections();

        Post post =  postsRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("posts not found with id: "+postId));
        return modelMapper.map(post,PostDTO.class);

    }

    public List<PostDTO> getAllPostsOfUser(Long userId) {
        List<Post> posts = postsRepository.findByUserId(userId);

        return posts
                .stream()
                .map(element -> modelMapper.map(element, PostDTO.class))
                .collect(Collectors.toList());

    }
}
