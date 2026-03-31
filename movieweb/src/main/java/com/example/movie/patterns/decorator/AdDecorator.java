package com.example.movie.patterns.decorator;

import java.util.Map;

public class AdDecorator extends VideoDecorator {

    public AdDecorator(VideoDisplay wrapper) {
        super(wrapper);
    }

    @Override
    public Map<String, Object> getDisplayData() {
        System.out.println("   ... [AdDecorator] Bọc hệ thống Quảng cáo (ad.mp4) đè lên dữ liệu.");
        Map<String, Object> data = super.getDisplayData();
        data.put("adUrl", "/api/videos/stream/ad.mp4");
        data.put("hasAd", true);
        return data;
    }
}
