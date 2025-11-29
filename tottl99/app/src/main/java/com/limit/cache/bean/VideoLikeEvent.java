package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class VideoLikeEvent {
    private final int type;
    private final int upNum;

    public VideoLikeEvent(int i, int i2) {
        this.upNum = i;
        this.type = i2;
    }

    public static /* synthetic */ VideoLikeEvent copy$default(VideoLikeEvent videoLikeEvent, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = videoLikeEvent.upNum;
        }
        if ((i3 & 2) != 0) {
            i2 = videoLikeEvent.type;
        }
        return videoLikeEvent.copy(i, i2);
    }

    public final int component1() {
        return this.upNum;
    }

    public final int component2() {
        return this.type;
    }

    public final VideoLikeEvent copy(int i, int i2) {
        return new VideoLikeEvent(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoLikeEvent)) {
            return false;
        }
        VideoLikeEvent videoLikeEvent = (VideoLikeEvent) obj;
        return this.upNum == videoLikeEvent.upNum && this.type == videoLikeEvent.type;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUpNum() {
        return this.upNum;
    }

    public int hashCode() {
        return (this.upNum * 31) + this.type;
    }

    public String toString() {
        return "VideoLikeEvent(upNum=" + this.upNum + ", type=" + this.type + ')';
    }
}
