package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class VideoDownloadEvent {
    private final boolean isStarted;

    public VideoDownloadEvent(boolean z) {
        this.isStarted = z;
    }

    public boolean isStarted() {
        return this.isStarted;
    }

    public String toString() {
        return "VideoDownloadEvent{isStarted=" + this.isStarted + '}';
    }
}
