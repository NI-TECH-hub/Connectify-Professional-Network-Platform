package com.example.posts_service.service;

import com.example.posts_service.entity.PostLike;
import com.example.posts_service.exceptions.BadRequestException;
import com.example.posts_service.exceptions.ResourceNotFoundException;
import com.example.posts_service.repository.PostLikeRepository;
import com.example.posts_service.repository.PostsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostsRepository postsRepository;

    public void likePost(Long postId,Long userId){
        log.info("Liking post with id:{}",postId);
        boolean exists = postsRepository.existsById(postId);
        if(!exists){
            throw new ResourceNotFoundException("Post with id: " + postId + " not found");
        }

        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId,postId);
        if(alreadyLiked){
            throw new BadRequestException("Post with id: " + postId + " already liked");
        }

        PostLike postLike = new PostLike();
        postLike.setPostId(postId);
        postLike.setUserId(userId);
        postLikeRepository.save(postLike);
        log.info("Post with id: {} liked successfully", postId);

    }

    public void unlikePost(Long postId, Long userId) {
        log.info("Unliking post with id:{}",postId);

        boolean exists = postLikeRepository.existsByUserIdAndPostId(userId,postId);
        if(!exists){
            throw new ResourceNotFoundException("Post with id: " + postId + " not found");

        }
        boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
        if(!alreadyLiked) throw new BadRequestException("Cannot unlike the post which is not liked.");

        postLikeRepository.deleteByUserIdAndPostId(userId,postId);
        log.info("Post with id: {} unliked successfully", postId);
    }
}
