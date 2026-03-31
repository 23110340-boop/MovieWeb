package com.example.movie.patterns.decorator;

import java.util.Map;

public abstract class VideoDecorator implements VideoDisplay {
    protected VideoDisplay wrapper;

    public VideoDecorator(VideoDisplay wrapper) {
        this.wrapper = wrapper;
    }

    @Override
    public Map<String, Object> getDisplayData() {
        return wrapper.getDisplayData();
    }
}
