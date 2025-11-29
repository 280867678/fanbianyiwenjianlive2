package com.video.editor.entity;

/* loaded from: classes9.dex */
public class Video {
    private long duration;

    /* renamed from: id */
    private int f4142id;
    private String videoName;
    private String videoPath;
    private long videoSize;

    public int getId() {
        return this.f4142id;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getVideoSize() {
        return this.videoSize;
    }

    public void setId(int i) {
        this.f4142id = i;
    }

    public void setVideoName(String str) {
        this.videoName = str;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setVideoSize(long j) {
        this.videoSize = j;
    }

    public String getVideoPath() {
        return this.videoPath;
    }
}
