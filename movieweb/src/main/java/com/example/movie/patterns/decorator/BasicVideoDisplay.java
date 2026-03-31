package com.example.movie.patterns.decorator;

import com.example.movie.model.Video;
import java.util.HashMap;
import java.util.Map;

public class BasicVideoDisplay implements VideoDisplay {

    private Video video;

    public BasicVideoDisplay(Video video) {
        this.video = video;
    }

    @Override
    public Map<String, Object> getDisplayData() {
        System.out.println("   ... [BasicVideoDisplay] Đang nạp dữ liệu video cơ bản (URL, Tiêu đề).");
        Map<String, Object> data = new HashMap<>();
        data.put("videoUrl", "/api/videos/stream/" + video.getFilename());
        data.put("title", video.getTitle());
        data.put("isPremium", video.isPremium());
        data.put("hasAd", false);
        data.put("hasSubtitle", false);
        return data;
    }
}
