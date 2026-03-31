package com.example.movie;

import com.example.movie.model.Video;
import com.example.movie.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final VideoRepository videoRepository;

    @Override
    public void run(String... args) throws Exception {
        if (videoRepository.count() == 0) {
            Video normalVideo = new Video();
            normalVideo.setTitle("Zootopia Tập 1 (Bản chuẩn)");
            normalVideo.setFilename("zootopia_tap1_normal.mp4");
            normalVideo.setPremium(false);
            videoRepository.save(normalVideo);

            Video premiumVideo = new Video();
            premiumVideo.setTitle("Zootopia Tập 2 (Premium)");
            premiumVideo.setFilename("zootopia_tap2_premium.mp4");
            premiumVideo.setPremium(true);
            videoRepository.save(premiumVideo);
            
            System.out.println("Inserted default videos into the database.");
        }
    }
}
