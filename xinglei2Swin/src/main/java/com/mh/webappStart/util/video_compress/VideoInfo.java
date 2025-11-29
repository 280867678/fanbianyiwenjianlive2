package com.mh.webappStart.util.video_compress;

public class VideoInfo {
    private int duration;
    private int height;
    private long size;
    private int width;

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VideoInfo{duration=");
        stringBuilder.append(this.duration);
        stringBuilder.append(", size=");
        stringBuilder.append(this.size);
        stringBuilder.append(", height=");
        stringBuilder.append(this.height);
        stringBuilder.append(", width=");
        stringBuilder.append(this.width);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
