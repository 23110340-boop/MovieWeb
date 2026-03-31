package com.example.movie.patterns.proxy;

import com.example.movie.model.User;
import com.example.movie.model.Video;
import com.example.movie.patterns.decorator.VideoDisplay;
import com.example.movie.repository.VideoRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import lombok.RequiredArgsConstructor;

@Service
@Primary
@RequiredArgsConstructor
public class ProxyVideoPlayer implements VideoPlayer {

    @Qualifier("realVideoPlayer")
    private final VideoPlayer realVideoPlayer;
    private final VideoRepository videoRepository;

    @Override
    public VideoDisplay playVideo(Long videoId, User user) {
        System.out.println("\n>>> [PROXY] Yêu cầu xem video ID: " + videoId);

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        if (video.isPremium()) {
            System.out.println(">>> [PROXY] Video này là PREMIUM. Đang kiểm tra quyền của người dùng...");
            if (user == null || !user.isPremium()) {
                System.out.println(">>> [PROXY] ❌ TỪ CHỐI TRUY CẬP: Người dùng không phải Premium.");
                throw new RuntimeException("Access Denied By Proxy: You must be a Premium user to watch this video!");
            }
            System.out.println(">>> [PROXY] ✅ CHO PHÉP: Người dùng Premium hợp lệ.");
        } else {
            System.out.println(">>> [PROXY] Video miễn phí. Không cần kiểm tra Premium.");
        }

        System.out.println(">>> [PROXY] Chuyển tiếp yêu cầu xử lý phát video cho RealVideoPlayer...");
        return realVideoPlayer.playVideo(videoId, user);
    }
}
