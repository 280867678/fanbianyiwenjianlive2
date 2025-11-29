package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class Video {
    private String imageUrl;
    private long length;
    private String title;
    private String videoUrl;

    public Video(String str, long j, String str2, String str3) {
        this.title = str;
        this.length = j;
        this.imageUrl = str2;
        this.videoUrl = str3;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public long getLength() {
        return this.length;
    }

    public void setLength(long j) {
        this.length = j;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }
}
