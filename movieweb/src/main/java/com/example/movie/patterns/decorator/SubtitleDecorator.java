package com.example.movie.patterns.decorator;

import java.util.Map;

public class SubtitleDecorator extends VideoDecorator {

    public SubtitleDecorator(VideoDisplay wrapper) {
        super(wrapper);
    }

    @Override
    public Map<String, Object> getDisplayData() {
        System.out.println("   ... [SubtitleDecorator] Bọc thêm đường dẫn Phụ đề (sub.vtt) vào dữ liệu.");
        Map<String, Object> data = super.getDisplayData();
        data.put("subUrl", "/api/videos/sub/sub.vtt");
        data.put("hasSubtitle", true);
        return data;
    }
}
