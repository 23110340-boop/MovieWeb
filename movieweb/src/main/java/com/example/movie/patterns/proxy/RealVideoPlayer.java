package com.example.movie.patterns.proxy;

import com.example.movie.model.User;
import com.example.movie.model.Video;
import com.example.movie.patterns.decorator.BasicVideoDisplay;
import com.example.movie.patterns.decorator.VideoDisplay;
import com.example.movie.patterns.decorator.AdDecorator;
import com.example.movie.patterns.decorator.SubtitleDecorator;
import com.example.movie.repository.VideoRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service("realVideoPlayer")
@RequiredArgsConstructor
public class RealVideoPlayer implements VideoPlayer {

    private final VideoRepository videoRepository;

    @Override
    public VideoDisplay playVideo(Long videoId, User user) {
        System.out.println(">>> [REAL SUBJECT] RealVideoPlayer đang chuẩn bị dữ liệu video...");
        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        // Basic display
        System.out.println(">>> [DECORATOR] Tạo đối tượng BasicVideoDisplay cốt lõi.");
        VideoDisplay display = new BasicVideoDisplay(video);

        if (video.isPremium()) {
            System.out.println(">>> [DECORATOR] Cấu hình Premium. Bắt đầu trang trí (Decorating)...");
            display = new SubtitleDecorator(display);
            display = new AdDecorator(display);
            System.out.println(">>> [DECORATOR] Hoàn tất bọc Decorator (Phụ đề + Quảng cáo).");
        } else {
            System.out.println(">>> [DECORATOR] Giữ nguyên BasicVideoDisplay, không trang trí thêm.");
        }

        return display;
    }
}
