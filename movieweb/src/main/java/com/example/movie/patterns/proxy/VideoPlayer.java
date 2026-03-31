package com.example.movie.patterns.proxy;

import com.example.movie.model.User;
import com.example.movie.patterns.decorator.VideoDisplay;

public interface VideoPlayer {
    VideoDisplay playVideo(Long videoId, User user);
}
